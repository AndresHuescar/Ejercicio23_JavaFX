package org.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;

public class Main extends Application {

    // Ruta de la base de datos SQLite. Se creará automáticamente en la raíz del proyecto.
    private static final String URL = "jdbc:sqlite:empleados.db";

    @Override
    public void start(Stage stage) {

        // Creo la base de datos y la tabla si no existen
        crearBaseDatos();

        // Inserto datos de ejemplo si la tabla está vacía
        insertarDatosIniciales();

        // Etiqueta principal de la ventana
        Label titulo = new Label("Listado de empleados");

        // Creo el TableView donde se mostrarán los empleados
        TableView<Empleado> tabla = new TableView<>();

        // Columna para el ID del empleado
        TableColumn<Empleado, Integer> columnaId = new TableColumn<>("ID");
        columnaId.setCellValueFactory(new PropertyValueFactory<>("id"));

        // Columna para el nombre del empleado
        TableColumn<Empleado, String> columnaNombre = new TableColumn<>("Nombre");
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        // Columna para el salario del empleado
        TableColumn<Empleado, Double> columnaSalario = new TableColumn<>("Salario");
        columnaSalario.setCellValueFactory(new PropertyValueFactory<>("salario"));

        // Ajusto el ancho de las columnas
        columnaId.setPrefWidth(80);
        columnaNombre.setPrefWidth(220);
        columnaSalario.setPrefWidth(120);

        // Añado las columnas a la tabla
        tabla.getColumns().addAll(columnaId, columnaNombre, columnaSalario);

        // Cargo los datos de la base de datos dentro del TableView
        tabla.setItems(cargarEmpleados());

        // Organizo los elementos en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(titulo, tabla);

        // Aplico estilo sencillo
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // Creo la escena principal
        Scene scene = new Scene(root, 550, 350);

        // Configuro y muestro la ventana
        stage.setTitle("Ejercicio 23 - JavaFX y Base de Datos");
        stage.setScene(scene);
        stage.show();
    }

    // Método para crear la tabla empleados si no existe
    private void crearBaseDatos() {
        String sql = """
                CREATE TABLE IF NOT EXISTS empleados (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    salario REAL NOT NULL
                );
                """;

        try (Connection conexion = DriverManager.getConnection(URL);
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(sql);

        } catch (SQLException e) {
            System.out.println("Error al crear la base de datos: " + e.getMessage());
        }
    }

    // Método para insertar datos iniciales solo si la tabla está vacía
    private void insertarDatosIniciales() {
        String comprobar = "SELECT COUNT(*) FROM empleados";
        String insertar = "INSERT INTO empleados (nombre, salario) VALUES (?, ?)";

        try (Connection conexion = DriverManager.getConnection(URL);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(comprobar)) {

            if (resultado.next() && resultado.getInt(1) == 0) {

                try (PreparedStatement ps = conexion.prepareStatement(insertar)) {

                    ps.setString(1, "Andrés");
                    ps.setDouble(2, 1500.00);
                    ps.executeUpdate();

                    ps.setString(1, "María");
                    ps.setDouble(2, 1800.50);
                    ps.executeUpdate();

                    ps.setString(1, "Carlos");
                    ps.setDouble(2, 2100.75);
                    ps.executeUpdate();
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar datos iniciales: " + e.getMessage());
        }
    }

    // Método para leer los empleados de la base de datos y devolverlos en una lista observable
    private ObservableList<Empleado> cargarEmpleados() {
        ObservableList<Empleado> empleados = FXCollections.observableArrayList();

        String sql = "SELECT id, nombre, salario FROM empleados";

        try (Connection conexion = DriverManager.getConnection(URL);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            while (resultado.next()) {
                int id = resultado.getInt("id");
                String nombre = resultado.getString("nombre");
                double salario = resultado.getDouble("salario");

                empleados.add(new Empleado(id, nombre, salario));
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar empleados: " + e.getMessage());
        }

        return empleados;
    }

    public static void main(String[] args) {
        launch();
    }

    // Clase modelo que representa un empleado
    public static class Empleado {

        private int id;
        private String nombre;
        private double salario;

        public Empleado(int id, String nombre, double salario) {
            this.id = id;
            this.nombre = nombre;
            this.salario = salario;
        }

        public int getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public double getSalario() {
            return salario;
        }
    }
}