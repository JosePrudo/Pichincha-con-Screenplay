# Simulación de crédito hipotecario con Screenplay

Pruebas de interfaz con Java, Selenium WebDriver, Serenity BDD y Cucumber. Los
escenarios recorren Proyecto, Finanzas, Personaliza, Resultados, Capacidades,
Contacto y Confirmación con datos ficticios. También comprueban campos
obligatorios y la conservación de datos al volver.

## Requisitos

- Java 17 o superior y Maven 3.9 o superior.
- Google Chrome instalado y conexión a Internet para acceder al simulador y
  descargar dependencias y, cuando sea necesario, el controlador de Chrome.

## Ejecución

### Desde VS Code

Abre la carpeta que contiene `pom.xml` como proyecto en VS Code, con las
extensiones de Java instaladas. Abre `src/test/java/com/pichincha/EjecutarSuite.java`
y pulsa **Run Java** sobre el método `main`. Este ejecutor llama a `mvn verify`:
lanza los runners en procesos paralelos y genera el informe al final. El
resultado y los errores aparecen en la terminal de VS Code.

Para ejecutar una sola sección desde el editor, abre su runner (`ProyectoIT`,
`FinanzasIT`, `PersonalizaIT`, `ResultadosIT`, `CapacidadesIT`, `ContactoIT` o
`ConfirmacionIT`) y pulsa **Run Test**. También puedes ejecutar `SimulacionIT`
para los recorridos completos. Estas ejecuciones individuales desde el editor
no agregan automáticamente el informe HTML; usa el ejecutor de la suite o
Maven para generarlo.

### Desde la terminal

Desde la raíz del proyecto:

```powershell
mvn verify
```

Las siete secciones tienen escenarios independientes que Maven ejecuta en
paralelo, con hasta siete procesos y un navegador aislado por escenario. Como
el simulador es secuencial, cada prueba completa primero las secciones
anteriores que necesita. Los recorridos integrales y la prueba de regreso se
mantienen; también se ejecutan dentro del mismo límite de procesos.

Para ajustar la concurrencia según los recursos disponibles, por ejemplo a
dos procesos:

```powershell
mvn verify "-Dparallel.forks=2"
```

Chrome se ejecuta en modo headless. Para usar otro entorno del simulador:

```powershell
mvn verify "-Dsimulador.url=https://ejemplo.test/"
```

Cada acción de navegador y cada paso de Cucumber incluyen una pausa de 1,2
segundos. Adicionalmente se usan esperas explícitas para las secciones; la
pausa no sustituye la espera de carga. El campo de fecha se establece con
eventos `input` y `change` porque su edición nativa varía entre navegadores.

El informe queda en `target/site/serenity/index.html`. Al iniciar una nueva
ejecución Maven se elimina el informe anterior y `verify` genera el nuevo al
terminar las pruebas, incluso si hay fallos. Si la ejecución se interrumpe
antes de generar el informe, puede quedar incompleto. No ejecutar dos
instancias del proyecto simultáneamente: comparten esa carpeta.

Por seguridad, las pruebas no autorizan la consulta de historial crediticio
ni pulsan **Aceptar y Enviar**. Comprueban que el botón se habilita tras
confirmar los datos, pero no realizan una solicitud de contacto real.

## Hallazgo conocido

Actualmente, al avanzar de Proyecto a Finanzas y pulsar **Volver**, el sitio
borra la selección de solicitud, vivienda y ciudad. El escenario de
conservación de datos deja constancia del fallo; por ello `mvn verify` devuelve
un código de error mientras el comportamiento persista.
