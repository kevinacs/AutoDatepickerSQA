@datepicker
Feature: Selección de fecha en el componente Datepicker

  @smoke
  Scenario: Seleccionar una fecha específica en el calendario
    Given que Kevin accede a la página del datepicker
    When selecciona la fecha "15" del mes "December" del año "2025"
    Then debería ver la fecha "12/15/2025" en el campo de entrada

  @regression
  Scenario: Seleccionar la fecha 10 del próximo mes
    Given que Kevin accede a la página del datepicker
    When selecciona la fecha "10" del próximo mes
    Then debería ver el día "10" en el campo de entrada

  @regression
  Scenario: Validar que el campo no permite edición manual
    Given que Kevin accede a la página del datepicker
    Then el campo de fecha debería estar deshabilitado para edición manual
