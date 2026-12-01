# language: es
Característica: Simulación de crédito de vivienda
  Como persona interesada en una vivienda
  Quiero recorrer el simulador
  Para revisar la información antes de enviar una solicitud

  Esquema del escenario: Recorrer las siete secciones sin enviar una solicitud
    Dado que la persona abre el simulador
    Entonces no puede continuar sin completar el proyecto
    Cuando registra el proyecto "<solicitud>", "<vivienda>" en "<ciudad>"
    Y registra sus finanzas como "<empleo>"
    Y personaliza el préstamo con cuota "<cuota>"
    Entonces se muestran los resultados de la simulación
    Cuando consulta su capacidad y completa sus datos ficticios
    Y elige contacto por "<contacto>" en la "<horario>"
    Entonces la confirmación resume el proyecto de "<ciudad>" y los datos ingresados
    Y puede confirmar la información sin enviar la solicitud

    Ejemplos:
      | solicitud  | vivienda    | ciudad    | empleo        | cuota    | contacto | horario |
      | individual | casa        | Quito     | empleado      | fija     | correo   | tarde   |
      | pareja     | apartamento | Guayaquil | independiente | variable | llamada  | mañana  |

  Escenario: Regresar conserva los datos del proyecto
    Dado que la persona abre el simulador
    Cuando registra el proyecto "pareja", "apartamento" en "Cuenca"
    Y vuelve al proyecto
    Entonces se conservan "pareja", "apartamento" y "Cuenca"
