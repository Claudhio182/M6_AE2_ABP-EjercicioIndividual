package com.startup.contactos.gestion_contactos.controlador;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping; // Asegúrate de que este import esté
import org.springframework.web.bind.annotation.PostMapping;

import com.startup.contactos.gestion_contactos.modelo.Contacto;
import com.startup.contactos.gestion_contactos.servicio.ContactoService;

import jakarta.validation.Valid;

@Controller
public class ContactoController {

    private final Logger log = LoggerFactory.getLogger(ContactoController.class);

    private final ContactoService contactoService;

    @Autowired
    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    // --- ESTE ES EL NUEVO MÉTODO ---
    /**
     * MÉTODO NUEVO: Redirección desde la raíz.
     * Mapea la URL raíz ("/") y redirige al listado de contactos.
     */
    @GetMapping("/")
    public String redirigirAListado() {
        log.info("Petición GET a /. Redirigiendo a /contactos.");
        return "redirect:/contactos";
    }
    // --- FIN DEL NUEVO MÉTODO ---


    /**
     * Acción para listar todos los contactos.
     * Mapeado a la URL (GET) /contactos
     */
    @GetMapping("/contactos")
    public String listarContactos(Model model) {
        log.info("Petición GET a /contactos. Obteniendo lista.");
        var contactos = contactoService.obtenerTodos();
        model.addAttribute("contactos", contactos);
        return "lista-contactos"; 
    }

    /**
     * Acción para mostrar el formulario de registro vacío.
     * Mapeado a la URL (GET) /contactos/nuevo
     */
    @GetMapping("/contactos/nuevo")
    public String mostrarFormulario(Model model) {
        log.info("Petición GET a /contactos/nuevo. Mostrando formulario.");
        model.addAttribute("contacto", new Contacto());
        return "form-contacto";
    }

    /**
     * Acción para recibir los datos del formulario (POST).
     * Mapeado a la URL (POST) /contactos/guardar
     */
    @PostMapping("/contactos/guardar")
    public String guardarContacto(
            @Valid Contacto contacto, 
            BindingResult bindingResult) {
        
        log.info("Petición POST a /contactos/guardar con datos: {}", contacto.getNombre());

        if (bindingResult.hasErrors()) {
            log.warn("Error de validación. Devolviendo al formulario.");
            return "form-contacto";
        }
        
        contactoService.registrarContacto(contacto);
        
        return "redirect:/contactos";
    }
}