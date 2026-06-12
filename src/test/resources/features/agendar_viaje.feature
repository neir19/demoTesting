Feature: Agendar viaje en Space & Beyond

  Como usuario de la plataforma Space & Beyond
  Quiero agendar un viaje interplanetario
  Para poder disfrutar de una experiencia turistica espacial

  Scenario Outline: Agendar viaje interplanetario exitosamente
    Given el usuario abre el sitio web de Space & Beyond
    When ingresa la fecha de partida "<fecha_partida>" y fecha de regreso "<fecha_regreso>"
    And selecciona <adultos> adulto(s) y <ninos> nino(s)
    And busca destinos disponibles
    And carga mas destinos
    And filtra por precio maximo de <precio_maximo>
    And selecciona el destino "<destino>"
    And ingresa el codigo promocional "<codigo_promocional>"
    And completa el formulario con nombre "<nombre>", email "<email>", SSN "<ssn>" y telefono "<telefono>"
    And adjunta el archivo "<ruta_archivo>"
    And acepta los terminos y condiciones
    And realiza el pago
    Then deberia ver el mensaje "Destination Booked"

    Examples:
      | destino | precio_maximo | fecha_partida | fecha_regreso | adultos | ninos | nombre       | email               | ssn            | telefono          | codigo_promocional | ruta_archivo                   |
      | Madan   | 5000          | 12/25/2026    | 01/05/2027    | 2       | 1     | Juan Perez   | juan@example.com    | 123-45-6789    | +34612345678      | ASTRO2026          | src/test/resources/test.txt |
