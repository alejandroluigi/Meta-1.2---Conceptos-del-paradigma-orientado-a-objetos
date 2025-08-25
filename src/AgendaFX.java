import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;


import java.sql.SQLException;

public class AgendaFX extends Application {

    private ListView<Persona> listaPersonas;
    private ListView<Telefono> listaTelefonos;
    private ObservableList<Persona> personas;
    private ObservableList<Telefono> telefonos;
    private PersonaDAO dao;

    @Override
    public void start(Stage stage) {
        dao = new PersonaDAO();
        personas = FXCollections.observableArrayList();
        telefonos = FXCollections.observableArrayList();

        listaPersonas = new ListView<>(personas);
        listaTelefonos = new ListView<>(telefonos);

        // Botones Personas
        Button btnAgregar = new Button("Agregar");
        Button btnEditar = new Button("Editar");
        Button btnEliminar = new Button("Eliminar");

        // Botones Teléfonos
        Button btnAgregarTel = new Button("Agregar Teléfono");
        Button btnEliminarTel = new Button("Eliminar Teléfono");

        // Layout
        HBox botonesPersonas = new HBox(10, btnAgregar, btnEditar, btnEliminar);
        HBox botonesTelefonos = new HBox(10, btnAgregarTel, btnEliminarTel);
        botonesPersonas.setPadding(new Insets(10));
        botonesTelefonos.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setLeft(listaPersonas);
        root.setCenter(listaTelefonos);
        root.setTop(botonesPersonas);
        root.setBottom(botonesTelefonos);

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Agenda");
        stage.show();

        // Cargar personas al inicio
        cargarPersonas();

        // Selección de persona → cargar teléfonos
        listaPersonas.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, nueva) -> {
            if (nueva != null) {
                cargarTelefonos(nueva.getId());
            }
        });

        // Agregar Persona
        btnAgregar.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Agregar Persona");
            dialog.setHeaderText("Nueva Persona");
            dialog.setContentText("Nombre:");
            dialog.showAndWait().ifPresent(nombre -> {
                TextInputDialog dialog2 = new TextInputDialog();
                dialog2.setTitle("Dirección");
                dialog2.setHeaderText("Nueva Persona");
                dialog2.setContentText("Dirección:");
                dialog2.showAndWait().ifPresent(direccion -> {
                    try {
                        dao.agregarPersona(nombre, direccion);
                        cargarPersonas();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                });
            });
        });

        // Editar Persona
        btnEditar.setOnAction(e -> {
            Persona seleccionada = listaPersonas.getSelectionModel().getSelectedItem();
            if (seleccionada == null) return;

            TextInputDialog dialog = new TextInputDialog(seleccionada.getNombre());
            dialog.setTitle("Editar Persona");
            dialog.setHeaderText("Modificar Persona");
            dialog.setContentText("Nombre:");
            dialog.showAndWait().ifPresent(nombre -> {
                TextInputDialog dialog2 = new TextInputDialog(seleccionada.getDireccion());
                dialog2.setTitle("Editar Dirección");
                dialog2.setHeaderText("Modificar Persona");
                dialog2.setContentText("Dirección:");
                dialog2.showAndWait().ifPresent(direccion -> {
                    try {
                        dao.actualizarPersona(new Persona(seleccionada.getId(), nombre, direccion));
                        cargarPersonas();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                });
            });
        });

        // Eliminar Persona
        btnEliminar.setOnAction(e -> {
            Persona seleccionada = listaPersonas.getSelectionModel().getSelectedItem();
            if (seleccionada == null) return;

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Eliminar");
            alert.setHeaderText("¿Seguro que quieres eliminar esta persona?");
            alert.setContentText(seleccionada.toString());

            alert.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {
                    try {
                        dao.eliminarPersona(seleccionada.getId());
                        cargarPersonas();
                        telefonos.clear();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            });
        });

        // Agregar Teléfono
        btnAgregarTel.setOnAction(e -> {
            Persona seleccionada = listaPersonas.getSelectionModel().getSelectedItem();
            if (seleccionada == null) return;

            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Agregar Teléfono");
            dialog.setHeaderText("Nuevo Teléfono para " + seleccionada.getNombre());
            dialog.setContentText("Número:");

            dialog.showAndWait().ifPresent(numero -> {
                try {
                    dao.agregarTelefono(seleccionada.getId(), numero);
                    cargarTelefonos(seleccionada.getId());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            });
        });

        // Eliminar Teléfono
        btnEliminarTel.setOnAction(e -> {
            Telefono seleccionado = listaTelefonos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) return;

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Eliminar Teléfono");
            alert.setHeaderText("¿Seguro que quieres eliminar este teléfono?");
            alert.setContentText(seleccionado.getTelefono());

            alert.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {
                    try {
                        dao.eliminarTelefono(seleccionado.getId());
                        cargarTelefonos(seleccionado.getPersonaId());
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            });
        });
    }
    // MÉTODOS AUXILIARES
    private void cargarPersonas() {
        try {
            personas.setAll(dao.listarPersonas());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void cargarTelefonos(int personaId) {
        try {
            telefonos.setAll(dao.listarTelefonos(personaId));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
