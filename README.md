# Ejercicio 23 - JavaFX y Base de Datos

## Descripción

Este proyecto corresponde al ejercicio 23 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una aplicación JavaFX que se conecte a una base de datos y muestre los datos de una tabla en un `TableView`.

En este proyecto se utiliza SQLite como base de datos local, por lo que no es necesario instalar un servidor de base de datos externo.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- SQLite
- JDBC
- IntelliJ IDEA

## Funcionamiento

La aplicación crea una base de datos llamada `empleados.db`.

Dentro de la base de datos se crea una tabla llamada `empleados` con los siguientes campos:

- `id`
- `nombre`
- `salario`

Si la tabla está vacía, el programa inserta algunos empleados de ejemplo.

Después, la aplicación carga los datos desde la base de datos y los muestra en una tabla visual mediante `TableView`.

## Datos mostrados

La tabla muestra tres columnas:

- ID
- Nombre
- Salario

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `TableView`: control utilizado para mostrar datos en forma de tabla.
- `TableColumn`: representa una columna dentro del TableView.
- `PropertyValueFactory`: conecta cada columna con una propiedad del objeto.
- `ObservableList`: lista observable utilizada por JavaFX para mostrar datos.
- `JDBC`: tecnología que permite conectar Java con una base de datos.
- `Connection`: representa la conexión con la base de datos.
- `Statement`: permite ejecutar sentencias SQL.
- `PreparedStatement`: permite ejecutar consultas SQL con parámetros.
- `ResultSet`: contiene los resultados obtenidos de una consulta SQL.
- `SQLite`: base de datos local utilizada en el proyecto.

## Estructura del proyecto

```text
Ejercicio23_JavaFX
 ├── pom.xml
 ├── empleados.db
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

También se puede ejecutar desde la terminal con:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
