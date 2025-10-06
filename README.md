# Automatización Datepicker - Serenity BDD

Este proyecto automatiza la interacción con el componente Datepicker de jQuery UI utilizando el patrón Screenplay de Serenity BDD.

## Tecnologías utilizadas
- Serenity BDD 4.2.16
- Cucumber JVM
- Screenplay Pattern
- Selenium WebDriver
- Java 21
- Gradle

## Cómo ejecutar la prueba

Desde la raíz del proyecto, ejecuta:

```
./gradlew clean test
```

Para ejecutar pruebas con una etiqueta específica:

```
./gradlew clean test -Dtags=@smoke
```

Para ejecutar un archivo `.feature` específico, configura el path en tu runner y luego corre:

```
./gradlew clean test
```

El reporte se genera automáticamente en:

```
target/site/serenity/index.html
```
