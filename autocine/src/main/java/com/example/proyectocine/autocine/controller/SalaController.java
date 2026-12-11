package com.example.proyectocine.autocine.controller;

import java.util.Comparator;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.proyectocine.autocine.dto.request.SalaRequest;
import com.example.proyectocine.autocine.dto.response.SalaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.model.TipoSala;
import com.example.proyectocine.autocine.service.SalaService;
import com.example.proyectocine.autocine.service.SedeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/salas")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class SalaController {

    private static final String VISTA = "salas/lista_sala";
    private static final int TAM_PAGINA = 10;

    private final SalaService salaService;
    private final SedeService sedeService;

    /** Lista de salas desde la BD. Filtros: ?q= (búsqueda) y ?page= (paginación). */
    @GetMapping
    public String lista(@RequestParam(required = false) String q,
                        @RequestParam(defaultValue = "1") int page,
                        Model model) {
        cargarLista(model, q, page);
        return VISTA;
    }

    /* ===================== MODAL: CREAR / EDITAR ===================== */

    /** Misma lista, con el modal abierto y vacío. */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        SalaRequest form = new SalaRequest();
        form.setEstado(true);
        model.addAttribute("form", form);

        cargarLista(model, null, 1);
        abrirModal(model, "crear", "/salas");
        return VISTA;
    }

    /** Misma lista, con el modal abierto y los datos de la sala. */
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        SalaResponse s = salaService.obtenerPorId(id);

        SalaRequest form = new SalaRequest();
        form.setNombre(s.getNombre());
        form.setCapacidad(s.getCapacidad());
        form.setTipo(s.getTipo());
        form.setFrecuenciaFm(s.getFrecuenciaFm());
        form.setEstado(s.getEstado());
        form.setSedeId(s.getSedeId());
        model.addAttribute("form", form);

        cargarLista(model, null, 1);
        abrirModal(model, "editar", "/salas/" + id + "/editar");
        return VISTA;
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute("form") SalaRequest form,
                        BindingResult result,
                        Model model,
                        RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                salaService.crear(form);
                ra.addFlashAttribute("mensaje", "Sala creada correctamente.");
                return "redirect:/salas";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model, null, 1);
        abrirModal(model, "crear", "/salas");
        return VISTA;
    }

    @PostMapping("/{id}/editar")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("form") SalaRequest form,
                             BindingResult result,
                             Model model,
                             RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                salaService.actualizar(id, form);
                ra.addFlashAttribute("mensaje", "Sala actualizada correctamente.");
                return "redirect:/salas";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model, null, 1);
        abrirModal(model, "editar", "/salas/" + id + "/editar");
        return VISTA;
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            salaService.eliminar(id);
            ra.addFlashAttribute("mensaje", "Sala eliminada.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/salas";
    }

    /* ===================== HELPERS ===================== */

    private void abrirModal(Model model, String modo, String accion) {
        model.addAttribute("abrirModal", true);
        model.addAttribute("modo", modo);
        model.addAttribute("accion", accion);
    }

    private void cargarLista(Model model, String q, int page) {
        String texto = q == null ? "" : q.trim().toLowerCase();

        List<SalaResponse> filtradas = salaService.listar().stream()
                .filter(s -> texto.isEmpty()
                        || contiene(s.getNombre(), texto)
                        || contiene(s.getSedeNombre(), texto)
                        || (s.getTipo() != null && contiene(s.getTipo().getEtiqueta(), texto)))
                .sorted(Comparator.comparing(SalaResponse::getSedeNombre, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(SalaResponse::getNombre, String.CASE_INSENSITIVE_ORDER))
                .toList();

        int total = filtradas.size();
        int paginas = Math.max(1, (int) Math.ceil(total / (double) TAM_PAGINA));
        int actual = Math.min(Math.max(page, 1), paginas);
        int desde = (actual - 1) * TAM_PAGINA;
        int hasta = Math.min(desde + TAM_PAGINA, total);

        model.addAttribute("salas", filtradas.subList(desde, hasta));
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("pagina", actual);
        model.addAttribute("paginas", paginas);
        model.addAttribute("total", total);
        model.addAttribute("mostrandoDesde", total == 0 ? 0 : desde + 1);
        model.addAttribute("mostrandoHasta", hasta);
        model.addAttribute("sedes", sedeService.listar());
        model.addAttribute("tipos", TipoSala.values());

        if (!model.containsAttribute("abrirModal")) {
            model.addAttribute("abrirModal", false);
        }
    }

    private static boolean contiene(String valor, String texto) {
        return valor != null && valor.toLowerCase().contains(texto);
    }

}
