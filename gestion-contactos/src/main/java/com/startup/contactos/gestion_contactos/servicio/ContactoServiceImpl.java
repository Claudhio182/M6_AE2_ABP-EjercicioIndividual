package com.startup.contactos.gestion_contactos.servicio;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger; // Importamos el Logger
import org.slf4j.LoggerFactory; // Importamos el LoggerFactory
import org.springframework.stereotype.Service;

import com.startup.contactos.gestion_contactos.modelo.Contacto;

/**
 * Implementación de la capa de servicio.
 * Esta clase contiene la lógica de negocio.
 * * @Service le dice a Spring: "Esta clase es un Bean de Servicio".
 * Spring creará una instancia (singleton) y la gestionará.
 */
@Service
public class ContactoServiceImpl implements ContactoService {

    // Creamos un Logger para esta clase
    private static final Logger log = LoggerFactory.getLogger(ContactoServiceImpl.class);

    // --- BASE DE DATOS TEMPORAL ---
    // (Solo para el prototipo, en un proyecto real aquí iría un Repositorio)
    private static List<Contacto> listaContactos = new ArrayList<>();
    
    // Bloque estático para añadir datos de prueba (opcional, pero útil)
    static {
        listaContactos.add(crearContacto("Ana", "ana@correo.com", "912345678"));
        listaContactos.add(crearContacto("Luis", "luis@correo.com", "987654321"));
    }
    // Método helper para crear contactos
    private static Contacto crearContacto(String n, String c, String t) {
        Contacto contacto = new Contacto();
        contacto.setNombre(n);
        contacto.setCorreo(c);
        contacto.setTelefono(t);
        return contacto;
    }
    // --- FIN BASE DE DATOS TEMPORAL ---


    @Override
    public void registrarContacto(Contacto contacto) {
        log.info("Registrando nuevo contacto: {}", contacto.getNombre());
        listaContactos.add(contacto);
    }

    @Override
    public List<Contacto> obtenerTodos() {
        log.debug("Obteniendo {} contactos de la lista.", listaContactos.size());
        return listaContactos;
    }

    @Override
    public Contacto buscarPorNombre(String nombre) {
        log.debug("Buscando contacto por nombre: {}", nombre);
        
        // Usamos la API de Streams de Java 8
        return listaContactos.stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombre))
                .findFirst() // Devuelve un Optional<Contacto>
                .orElse(null); // Si no lo encuentra, devuelve null
    }
}