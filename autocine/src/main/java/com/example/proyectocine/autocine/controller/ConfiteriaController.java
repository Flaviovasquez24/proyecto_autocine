package com.example.proyectocine.autocine.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.proyectocine.autocine.dto.request.ConfiteriaRequest;
import com.example.proyectocine.autocine.dto.response.ConfiteriaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.service.ConfiteriaService;
import com.example.proyectocine.autocine.service.SedeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/confiteria")
@RequiredArgsConstructor
public class ConfiteriaController {

    private static final String VISTA_ADMIN = "confiteria/lista_confiteria_admin";
       private static final String VISTA_CLIENTE = "confiteria/lista_confiteria_cliente";

       /** Tipos disponibles en el formulario (los mismos que usa el catálogo del cliente). */
       private static final List<String> TIPOS =
               List.of("Bebidas", "Combos", "Dulces", "Popcorn / Canchita", "Snacks");

       private final ConfiteriaService confiteriaService;
       private final SedeService sedeService;

       /* ===================== LISTA ===================== */

       /**
        * Confitería.
        * - ADMIN: lista_confiteria_admin (gestión de productos).
        * - Resto: lista_confiteria_cliente (catálogo).
        */
       @GetMapping
       public String lista(Model model, Authentication auth) {
           if (esAdmin(auth)) {
               cargarAdmin(model);
               return VISTA_ADMIN;
           }

           model.addAttribute("productos", confiteriaService.listar());
           model.addAttribute("sedes", sedeService.listar());
           return VISTA_CLIENTE;
       }

       /* ===================== MODAL: CREAR / EDITAR ===================== */

       /** Misma lista, con el modal abierto y vacío. */
       @GetMapping("/nuevo")
       @PreAuthorize("hasRole('ADMIN')")
       public String nuevo(Model model) {
           ConfiteriaRequest form = new ConfiteriaRequest();
           form.setEstado(true);
           model.addAttribute("form", form);

           cargarAdmin(model);
           abrirModal(model, "crear", "/confiteria");
           return VISTA_ADMIN;
       }

       /** Misma lista, con el modal abierto y los datos del producto. */
       @GetMapping("/{id}/editar")
       @PreAuthorize("hasRole('ADMIN')")
       public String editar(@PathVariable Long id, Model model) {
           ConfiteriaResponse p = confiteriaService.obtenerPorId(id);

           ConfiteriaRequest form = new ConfiteriaRequest();
           form.setNombre(p.getNombre());
           form.setDescripcion(p.getDescripcion());
           form.setPrecio(p.getPrecio());
           form.setStock(p.getStock());
           form.setTipo(p.getTipo());
           form.setEstado(p.getEstado());
           form.setSedeId(p.getSedeId());
           model.addAttribute("form", form);

           cargarAdmin(model);
           abrirModal(model, "editar", "/confiteria/" + id + "/editar");
           return VISTA_ADMIN;
       }

       @PostMapping
       @PreAuthorize("hasRole('ADMIN')")
       public String crear(@Valid @ModelAttribute ("form") ConfiteriaRequest form,
                           BindingResult result,
                           Model model,
                           RedirectAttributes ra) {
           if (!result.hasErrors()) {
               try {
                   confiteriaService.crear(form);
                   ra.addFlashAttribute("mensaje", "Producto creado correctamente.");
                   return "redirect:/confiteria";
               } catch (BadRequestException | ResourceNotFoundException ex) {
                   model.addAttribute("errorModal", ex.getMessage());
               }
           }
           cargarAdmin(model);
           abrirModal(model, "crear", "/confiteria");
           return VISTA_ADMIN;
       }

       @PostMapping("/{id}/editar")
       @PreAuthorize("hasRole('ADMIN')")
       public String actualizar(@PathVariable Long id,
                                @Valid @ModelAttribute("form") ConfiteriaRequest form,
                                BindingResult result,
                                Model model,
                                RedirectAttributes ra) {
           if (!result.hasErrors()) {
               try {
                   confiteriaService.actualizar(id, form);
                   ra.addFlashAttribute("mensaje", "Producto actualizado correctamente.");
                   return "redirect:/confiteria";
               } catch (BadRequestException | ResourceNotFoundException ex) {
                   model.addAttribute("errorModal", ex.getMessage());
               }
           }
           cargarAdmin(model);
           abrirModal(model, "editar", "/confiteria/" + id + "/editar");
           return VISTA_ADMIN;
       }

       /* ===================== HELPERS ===================== */

       private boolean esAdmin(Authentication auth) {
           return auth != null && auth.getAuthorities().stream()
                   .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
       }

       /** Datos de la lista de admin (tabla + catálogos del formulario). */
       private void cargarAdmin(Model model) {
           model.addAttribute("productos", confiteriaService.listar());
           model.addAttribute("sedes", sedeService.listar());
           model.addAttribute("tipos", TIPOS);
           model.addAttribute("abrirModal", false);
       }

       private void abrirModal(Model model, String modo, String accion) {
           model.addAttribute("abrirModal", true);
           model.addAttribute("modo", modo);
           model.addAttribute("accion", accion);
       }

}
