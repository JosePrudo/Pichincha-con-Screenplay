package com.pichincha;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EjecutarSuite {
    private EjecutarSuite() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        int procesos = Integer.parseInt(System.getProperty("parallel.forks", "7"));
        if (procesos < 1) {
            throw new IllegalArgumentException("parallel.forks debe ser un número entero mayor que cero");
        }

        Path proyecto = buscarProyecto(Path.of(System.getProperty("user.dir")).toAbsolutePath());
        List<String> comando = new ArrayList<>();
        if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("windows")) {
            comando.addAll(List.of("cmd.exe", "/d", "/c", "mvn.cmd"));
        } else {
            comando.add("mvn");
        }
        comando.addAll(List.of("-B", "verify", "-Dparallel.forks=" + procesos));

        System.out.println("Ejecutando pruebas en " + proyecto + " con hasta " + procesos + " procesos.");
        Process proceso = new ProcessBuilder(comando).directory(proyecto.toFile()).inheritIO().start();
        int resultado;
        try {
            resultado = proceso.waitFor();
        } catch (InterruptedException e) {
            proceso.destroy();
            Thread.currentThread().interrupt();
            throw e;
        }
        if (resultado != 0) {
            throw new IllegalStateException("Maven terminó con código " + resultado
                    + ". Revisa la salida y el informe de Serenity.");
        }
        System.out.println("Informe: " + proyecto.resolve("target").resolve("site")
                .resolve("serenity").resolve("index.html"));
    }

    private static Path buscarProyecto(Path directorio) {
        Path actual = directorio;
        while (actual != null) {
            if (Files.isRegularFile(actual.resolve("pom.xml"))) {
                return actual;
            }
            actual = actual.getParent();
        }
        throw new IllegalStateException("No se encontró pom.xml desde " + directorio
                + ". Abre la carpeta del proyecto en VS Code y ejecuta el runner allí.");
    }
}
