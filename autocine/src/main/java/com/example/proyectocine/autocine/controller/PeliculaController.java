package com.example.proyectocine.autocine.controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.proyectocine.autocine.dto.request.PeliculaRequest;
import com.example.proyectocine.autocine.dto.response.FuncionResponse;
import com.example.proyectocine.autocine.dto.response.PeliculaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.service.CategoriaService;
import com.example.proyectocine.autocine.service.FuncionService;
import com.example.proyectocine.autocine.service.PeliculaService;
import com.example.proyectocine.autocine.service.SedeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller 
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private static final String VISTA_ADMIN = "peliculas/lista_pelicula_admin";
    private static final String VISTA_CLIENTE = "peliculas/lista_pelicula_cliente";
    private static final ZoneId LIMA = ZoneId.of("America/Lima");

    private final PeliculaService peliculaService;
    private final CategoriaService categoriaService;
    private final SedeService sedeService;
    private final FuncionService funcionService;

    /* ===================== LISTA ===================== */

    /**
     * ADMIN: lista_pelicula_admin (filtros ?estado=&q=).
     * Resto: lista_pelicula_cliente (solo activas; filtro ?sedeId=).
     */
    @GetMapping
    public String lista(@RequestParam(required = false) Long sedeId,
                        @RequestParam(required = false) String estado,
                        @RequestParam(required = false) String q,
                        Model model,
                        Authentication auth) {

        if (esAdmin(auth)) {
            cargarAdmin(model, estado, q);
            return VISTA_ADMIN;
        }

        List<PeliculaResponse> peliculas = peliculaService.listar();

        if (sedeId != null) {
            Set<Long> ids = funcionService.listar().stream()
                    .filter(f -> sedeId.equals(f.getSedeId()))
                    .map(FuncionResponse::getPeliculaId)
                    .collect(Collectors.toSet());
            peliculas = peliculas.stream().filter(p -> ids.contains(p.getId())).toList();
        }

        peliculas = peliculas.stream()
                .filter(p -> !Boolean.FALSE.equals(p.getEstado()))
                .toList();

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("sedes", sedeService.listar());
        return VISTA_CLIENTE;
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("pelicula", peliculaService.obtenerPorId(id));
        model.addAttribute("funciones", funcionService.listarPorPelicula(id));
        model.addAttribute("sedes", sedeService.listar());
        return "peliculas/detalle_pelicula";
    }

    /* ===================== MODAL: CREAR / EDITAR ===================== */

    /** Misma lista, con el modal abierto y vacío. */
    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String nuevo(Model model) {
        PeliculaRequest form = new PeliculaRequest();
        form.setEstado(true);
        model.addAttribute("form", form);

        cargarAdmin(model, null, null);
        abrirModal(model, "crear", "/peliculas");
        return VISTA_ADMIN;
    }

    /** Misma lista, con el modal abierto y los datos de la película. */
    @GetMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String editar(@PathVariable Long id, Model model) {
        PeliculaResponse p = peliculaService.obtenerPorId(id);

        PeliculaRequest form = new PeliculaRequest();
        form.setTitulo(p.getTitulo());
        form.setSinopsis(p.getSinopsis());
        form.setDuracionMin(p.getDuracionMin());
        form.setClasificacion(p.getClasificacion());
        form.setFechaEstreno(p.getFechaEstreno());
        form.setImagenUrl(p.getImagenUrl());
        form.setEstado(p.getEstado());
        form.setCategoriaId(p.getCategoriaId());
        model.addAttribute("form", form);

        cargarAdmin(model, null, null);
        abrirModal(model, "editar", "/peliculas/" + id + "/editar");
        return VISTA_ADMIN;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String crear(@Valid @ModelAttribute("form") PeliculaRequest form,
                        BindingResult result,
                        Model model,
                        RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                peliculaService.crear(form);
                ra.addFlashAttribute("mensaje", "Película creada correctamente.");
                return "redirect:/peliculas";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarAdmin(model, null, null);
        abrirModal(model, "crear", "/peliculas");
        return VISTA_ADMIN;
    }

    @PostMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("form") PeliculaRequest form,
                             BindingResult result,
                             Model model,
                             RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                peliculaService.actualizar(id, form);
                ra.addFlashAttribute("mensaje", "Película actualizada correctamente.");
                return "redirect:/peliculas";
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarAdmin(model, null, null);
        abrirModal(model, "editar", "/peliculas/" + id + "/editar");
        return VISTA_ADMIN;
    }

    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            peliculaService.eliminar(id);
            ra.addFlashAttribute("mensaje", "Película eliminada.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/peliculas";
    }

    /* ===================== HELPERS ===================== */

    private boolean esAdmin(Authentication auth) {
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private void abrirModal(Model model, String modo, String accion) {
        model.addAttribute("abrirModal", true);
        model.addAttribute("modo", modo);
        model.addAttribute("accion", accion);
    }

    private static String estadoDe(PeliculaResponse p, LocalDate hoy) {
        if (Boolean.FALSE.equals(p.getEstado())) return "archivada";
        if (p.getFechaEstreno() != null && p.getFechaEstreno().isAfter(hoy)) return "proximamente";
        return "cartelera";
    }

    /** Datos de la lista de admin: filtrada, con estado por película y contadores. */
    private void cargarAdmin(Model model, String estado, String q) {
        LocalDate hoy = LocalDate.now(LIMA);
        List<PeliculaResponse> todas = peliculaService.listar();

        Map<Long, String> estados = new HashMap<>();
        todas.forEach(p -> estados.put(p.getId(), estadoDe(p, hoy)));

        String filtro = (estado == null || estado.isBlank()) ? "todas" : estado;
        String texto = q == null ? "" : q.trim().toLowerCase();

        List<PeliculaResponse> vista = todas.stream()
                .filter(p -> filtro.equals("todas") || filtro.equals(estados.get(p.getId())))
                .filter(p -> texto.isEmpty()
                        || (p.getTitulo() != null && p.getTitulo().toLowerCase().contains(texto)))
                .toList();

        model.addAttribute("peliculas", vista);
        model.addAttribute("estados", estados);
        model.addAttribute("filtro", filtro);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("nTodas", todas.size());
        model.addAttribute("nCartelera", estados.values().stream().filter("cartelera"::equals).count());
        model.addAttribute("nProximamente", estados.values().stream().filter("proximamente"::equals).count());
        model.addAttribute("nArchivadas", estados.values().stream().filter("archivada"::equals).count());
        model.addAttribute("categorias", categoriaService.listar());

        if (!model.containsAttribute("abrirModal")) {
            model.addAttribute("abrirModal", false);
        }
    }
    
}