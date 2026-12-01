# language: es
Característica: Validación independiente de las secciones del simulador
  Cada escenario abre su propia sesión y recorre las secciones previas necesarias.

  Antecedentes:
    Dado que la persona abre el simulador

  @proyecto
  Escenario: Completar el proyecto de vivienda
    Entonces no puede continuar sin completar el proyecto
    Cuando registra el proyecto "individual", "casa" en "Quito"

  @finanzas
  Escenario: Completar la situación financiera
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"

  @personaliza
  Escenario: Personalizar el crédito de vivienda
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"
    Y personaliza el préstamo con cuota "fija"
    Entonces se muestran los resultados de la simulación

  @resultados
  Escenario: Consultar los resultados
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"
    Y personaliza el préstamo con cuota "fija"
    Entonces se muestran los resultados de la simulación

  @capacidades
  Escenario: Completar los datos de capacidad
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"
    Y personaliza el préstamo con cuota "fija"
    Y consulta su capacidad y completa sus datos ficticios

  @contacto
  Escenario: Seleccionar preferencias de contacto
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"
    Y personaliza el préstamo con cuota "fija"
    Y consulta su capacidad y completa sus datos ficticios
    Y elige contacto por "correo" en la "tarde"

  @confirmacion
  Escenario: Revisar la confirmación sin enviar
    Cuando registra el proyecto "individual", "casa" en "Quito"
    Y registra sus finanzas como "empleado"
    Y personaliza el préstamo con cuota "fija"
    Y consulta su capacidad y completa sus datos ficticios
    Y elige contacto por "correo" en la "tarde"
    Entonces la confirmación resume el proyecto de "Quito" y los datos ingresados
    Y puede confirmar la información sin enviar la solicitud
