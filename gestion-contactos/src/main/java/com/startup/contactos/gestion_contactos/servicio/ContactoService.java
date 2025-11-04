package com.startup.contactos.gestion_contactos.servicio;

import java.util.List;

import com.startup.contactos.gestion_contactos.modelo.Contacto;

/**
 * Interfaz (Contrato) que define las operaciones de negocio
 * para la gestión de contactos.
 * Usar interfaces es una buena práctica para la abstracción.
 */
public interface ContactoService {

    /**
     * Registra un nuevo contacto en el sistema.
     * @param contacto El objeto Contacto a guardar.
     */
    void registrarContacto(Contacto contacto);

    /**
     * Devuelve una lista con todos los contactos registrados.
     * @return Una lista de objetos Contacto.
     */
    List<Contacto> obtenerTodos();

    /**
     * Busca un contacto por su nombre (no sensible a mayúsculas).
     * @param nombre El nombre a buscar.
     * @return El Contacto encontrado o null si no existe.
     */
    Contacto buscarPorNombre(String nombre);
}