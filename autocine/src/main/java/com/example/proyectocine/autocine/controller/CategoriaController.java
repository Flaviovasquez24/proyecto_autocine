package com.example.proyectocine.autocine.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.proyectocine.autocine.dto.request.CategoriaRequest;
import com.example.proyectocine.autocine.dto.response.CategoriaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.service.CategoriaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/categorias")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class CategoriaController {

    private static final String VISTA = "categorias/lista_categoria";

    private final CategoriaService categoriaService;

    /* ===================== LISTA ===================== */

    @GetMapping
    public String lista(Model model) {
        cargarLista(model);
        return VISTA;
    }

    /* ===================== MODAL: CREAR / EDITAR ===================== */

    /** Misma lista, con el modal abierto y vacío. */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("form", new CategoriaRequest());

        cargarLista(model);
        abrirModal(model, "crear", "/categorias");
        return VISTA;
    }

    /** Misma lista, con el modal abierto y los datos de la categoría. */
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        CategoriaResponse c = categoriaService.obtenerPorId(id);

        CategoriaRequest form = new CategoriaRequest();
        form.setNombre(c.getNombre());
        form.setDescripcion(c.getDescripcion());
        model.addAttribute("form", form);

        cargarLista(model);
        abrirModal(model, "editar", "/categorias/" + id + "/editar");
        return VISTA;
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute("form") CategoriaRequest form,
                        BindingResult result,
                        Model model,
                        RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                categoriaService.crear(form);
                ra.addFlashAttribute("mensaje", "Categoría creada correctamente.");
                return "redirect:/categorias";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model);
        abrirModal(model, "crear", "/categorias");
        return VISTA;
    }

    @PostMapping("/{id}/editar")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("form") CategoriaRequest form,
                             BindingResult result,
                             Model model,
                             RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                categoriaService.actualizar(id, form);
                ra.addFlashAttribute("mensaje", "Categoría actualizada correctamente.");
                return "redirect:/categorias";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model);
        abrirModal(model, "editar", "/categorias/" + id + "/editar");
        return VISTA;
    }

    /* ===================== HELPERS ===================== */

    private void cargarLista(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("abrirModal", false);
    }

    private void abrirModal(Model model, String modo, String accion) {
        model.addAttribute("abrirModal", true);
        model.addAttribute("modo", modo);
        model.addAttribute("accion", accion);
    }

}
