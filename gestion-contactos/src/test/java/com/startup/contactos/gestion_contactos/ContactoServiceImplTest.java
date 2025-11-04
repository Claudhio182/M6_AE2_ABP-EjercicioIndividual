package com.startup.contactos.gestion_contactos;

// Importamos las clases necesarias de JUnit 5
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Importamos las aserciones estáticas (assertEquals, assertTrue, etc.)
import static org.junit.jupiter.api.Assertions.*;

import com.startup.contactos.gestion_contactos.modelo.Contacto;
import com.startup.contactos.gestion_contactos.servicio.ContactoService;
import com.startup.contactos.gestion_contactos.servicio.ContactoServiceImpl;

import java.util.List;

/**
 * Prueba de unidad para ContactoServiceImpl.
 * * NO usamos @SpringBootTest porque es una prueba unitaria pura,
 * no necesitamos levantar todo Spring.
 */
class ContactoServiceImplTest {

    // El objeto que vamos a probar
    private ContactoService contactoService;

    /**
     * @BeforeEach: Este método se ejecuta ANTES de cada método @Test.
     * Lo usamos para reiniciar el estado y asegurar que las pruebas
     * no interfieran entre sí.
     */
    @BeforeEach
    void setUp() {
        // Creamos una nueva instancia del servicio
        contactoService = new ContactoServiceImpl();
        
        // ¡MUY IMPORTANTE!
        // Como estamos usando una lista estática en el servicio (la BDD temporal),
        // debemos limpiarla antes de cada prueba para que un test no
        // afecte al siguiente.
        contactoService.obtenerTodos().clear();
    }

    /**
     * Prueba que el servicio agrega un contacto correctamente.
     */
    @Test
    void deberiaRegistrarUnContacto() {
        // 1. Preparación (Given)
        Contacto nuevo = new Contacto();
        nuevo.setNombre("Carlos");
        nuevo.setCorreo("carlos@test.com");
        
        // 2. Acción (When)
        contactoService.registrarContacto(nuevo);

        // 3. Verificación (Then)
        assertEquals(1, contactoService.obtenerTodos().size(), "La lista debería tener 1 contacto");
        assertEquals("Carlos", contactoService.obtenerTodos().get(0).getNombre(), "El nombre no coincide");
    }

    /**
     * Prueba que el servicio lista los contactos correctamente.
     * (En este caso, prueba que la lista está vacía al inicio).
     */
    @Test
    void deberiaDevolverListaVaciaAlInicio() {
        // 1. Preparación (Given)
        // (setUp() ya limpió la lista)
        
        // 2. Acción (When)
        List<Contacto> lista = contactoService.obtenerTodos();

        // 3. Verificación (Then)
        assertNotNull(lista, "La lista no debería ser nula");
        assertTrue(lista.isEmpty(), "La lista debería estar vacía");
    }

    /**
     * Prueba el método de búsqueda por nombre.
     */
    @Test
    void deberiaBuscarContactoPorNombre() {
        // 1. Preparación (Given)
        Contacto c1 = new Contacto();
        c1.setNombre("Maria");
        c1.setCorreo("maria@test.com");
        contactoService.registrarContacto(c1);
        
        // 2. Acción (When)
        Contacto encontrado = contactoService.buscarPorNombre("Maria");
        Contacto noEncontrado = contactoService.buscarPorNombre("Pedro");

        // 3. Verificación (Then)
        assertNotNull(encontrado, "Debería haber encontrado a Maria");
        assertEquals("maria@test.com", encontrado.getCorreo());
        assertNull(noEncontrado, "No debería haber encontrado a Pedro");
    }
}