/*import org.junit.jupiter.api.*;
import java.sql.SQLException;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PersonaDAOTest {

    private static PersonaDAO dao;

    @BeforeAll
    static void setup() {
        dao = new PersonaDAO();
    }

    @Test
    @Order(1)
    void testAgregarYListarPersona() throws SQLException {
        // Crear persona temporal
        dao.agregarPersona("TestNombre1", "TestDireccion1");

        // Comprobar que se agregó
        List<Persona> personas = dao.listarPersonas();
        boolean existe = personas.stream()
                .anyMatch(p -> p.getNombre().equals("TestNombre1") &&
                        p.getDireccion().equals("TestDireccion1"));
        Assertions.assertTrue(existe, "La persona debe estar en la lista");

        // Limpiar datos
        Persona p = personas.stream()
                .filter(per -> per.getNombre().equals("TestNombre1"))
                .findFirst()
                .orElseThrow();
        dao.eliminarPersona(p.getId());
    }

    @Test
    @Order(2)
    void testActualizarPersona() throws SQLException {
        // Crear persona temporal
        dao.agregarPersona("TestNombre2", "TestDireccion2");
        Persona p = dao.listarPersonas().stream()
                .filter(per -> per.getNombre().equals("TestNombre2"))
                .findFirst()
                .orElseThrow();

        // Actualizar
        dao.actualizarPersona(p.getId(), "NombreModificado", "DireccionModificada");

        // Verificar actualización
        Persona actualizado = dao.listarPersonas().stream()
                .filter(per -> per.getId() == p.getId())
                .findFirst()
                .orElseThrow();
        Assertions.assertEquals("NombreModificado", actualizado.getNombre());
        Assertions.assertEquals("DireccionModificada", actualizado.getDireccion());

        // Limpiar
        dao.eliminarPersona(actualizado.getId());
    }

    @Test
    @Order(3)
    void testEliminarPersona() throws SQLException {
        // Crear persona temporal
        dao.agregarPersona("EliminarTemporal", "DireccionTemp");
        Persona p = dao.listarPersonas().stream()
                .filter(per -> per.getNombre().equals("EliminarTemporal"))
                .findFirst()
                .orElseThrow();

        // Eliminar
        dao.eliminarPersona(p.getId());

        // Verificar eliminación
        List<Persona> personas = dao.listarPersonas();
        boolean existe = personas.stream()
                .anyMatch(per -> per.getId() == p.getId());
        Assertions.assertFalse(existe, "La persona debe haber sido eliminada");
    }
}
*/