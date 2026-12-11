package com.example.proyectocine.autocine.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.springframework.format.annotation.DateTimeFormat;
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

import com.example.proyectocine.autocine.dto.request.FuncionRequest;
import com.example.proyectocine.autocine.dto.response.DiaFuncionResponse;
import com.example.proyectocine.autocine.dto.response.FuncionResponse;
import com.example.proyectocine.autocine.dto.response.SalaResponse;
import com.example.proyectocine.autocine.exception.BadRequestException;
import com.example.proyectocine.autocine.exception.ResourceNotFoundException;
import com.example.proyectocine.autocine.service.FuncionService;
import com.example.proyectocine.autocine.service.PeliculaService;
import com.example.proyectocine.autocine.service.SalaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/funciones")
@RequiredArgsConstructor
public class FuncionController {

    private static final String VISTA_LISTA = "funciones/lista_funcion";
    private static final ZoneId LIMA = ZoneId.of("America/Lima");
    private static final int MAX_DIAS = 14;
    private static final String[] DIAS_SEMANA = {"Dom", "Lun", "Mar", "Mié", "Jue", "Vie", "Sáb"};
    private static final String[] MESES = {"Ene", "Feb", "Mar", "Abr", "May", "Jun",
                                           "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};

    private final FuncionService funcionService;
    private final PeliculaService peliculaService;
    private final SalaService salaService;

    /** Cliente: /funciones?peliculaId=X lleva al detalle de la película. */
    @GetMapping(params = "peliculaId")
    public String porPelicula(@RequestParam Long peliculaId) {
        return "redirect:/peliculas/" + peliculaId;
    }

    /**
     * Administración: programación de funciones desde la BD.
     * Filtros opcionales: ?fecha=yyyy-MM-dd (día) y ?salaId= (pantalla).
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String lista(@RequestParam(required = false)
                        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                        @RequestParam(required = false) Long salaId,
                        Model model) {

        cargarLista(model, fecha, salaId);
        return VISTA_LISTA;
    }

    /* ===================== MODAL: CREAR / EDITAR ===================== */

    /** Misma lista, con el modal abierto y vacío. */
    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String nuevo(Model model) {
        FuncionRequest form = new FuncionRequest();
        form.setEstado(true);
        model.addAttribute("form", form);

        cargarLista(model, null, null);
        abrirModal(model, "crear", "/funciones");
        return VISTA_LISTA;
    }

    /** Misma lista (en el día de la función), con el modal abierto y sus datos. */
    @GetMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String editar(@PathVariable Long id, Model model) {
        FuncionResponse f = funcionService.obtenerPorId(id);

        FuncionRequest form = new FuncionRequest();
        form.setFechaHora(f.getFechaHora());
        form.setPrecio(f.getPrecio());
        form.setEstado(f.getEstado());
        form.setPeliculaId(f.getPeliculaId());
        form.setSalaId(f.getSalaId());
        model.addAttribute("form", form);

        cargarLista(model, f.getFechaHora().toLocalDate(), null);
        abrirModal(model, "editar", "/funciones/" + id + "/editar");
        return VISTA_LISTA;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String crear(@Valid @ModelAttribute("form") FuncionRequest form,
                        BindingResult result,
                        Model model,
                        RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                FuncionResponse creada = funcionService.crear(form);
                ra.addFlashAttribute("mensaje", "Función creada correctamente.");
                return volverALista(creada.getFechaHora().toLocalDate(), null, ra);
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model, diaDe(form), null);
        abrirModal(model, "crear", "/funciones");
        return VISTA_LISTA;
    }

    @PostMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("form") FuncionRequest form,
                             BindingResult result,
                             Model model,
                             RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                FuncionResponse actualizada = funcionService.actualizar(id, form);
                ra.addFlashAttribute("mensaje", "Función actualizada correctamente.");
                return volverALista(actualizada.getFechaHora().toLocalDate(), null, ra);
            } catch (BadRequestException | ResourceNotFoundException ex) {
                model.addAttribute("errorModal", ex.getMessage());
            }
        }
        cargarLista(model, diaDe(form), null);
        abrirModal(model, "editar", "/funciones/" + id + "/editar");
        return VISTA_LISTA;
    }

    /** Bloquea / desbloquea una función (botón del candado). */
    @PostMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    public String alternarEstado(@PathVariable Long id,
                                 @RequestParam(required = false)
                                 @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                                 @RequestParam(required = false) Long salaId,
                                 RedirectAttributes ra) {
        try {
            FuncionResponse f = funcionService.alternarEstado(id);
            ra.addFlashAttribute("mensaje",
                    Boolean.TRUE.equals(f.getEstado()) ? "Función desbloqueada." : "Función bloqueada.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return volverALista(fecha, salaId, ra);
    }

    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id,
                           @RequestParam(required = false)
                           @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                           @RequestParam(required = false) Long salaId,
                           RedirectAttributes ra) {
        try {
            funcionService.eliminar(id);
            ra.addFlashAttribute("mensaje", "Función eliminada.");
        } catch (BadRequestException | ResourceNotFoundException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return volverALista(fecha, salaId, ra);
    }

    /* ===================== HELPERS ===================== */

    private void abrirModal(Model model, String modo, String accion) {
        model.addAttribute("abrirModal", true);
        model.addAttribute("modo", modo);
        model.addAttribute("accion", accion);
    }

    private static LocalDate diaDe(FuncionRequest form) {
        return form.getFechaHora() != null ? form.getFechaHora().toLocalDate() : null;
    }

    /** Datos de la programación: días, filtro de pantallas y bloques de funciones del día. */
    private void cargarLista(Model model, LocalDate fecha, Long salaId) {
        LocalDateTime ahora = LocalDateTime.now(LIMA);
        LocalDate hoy = ahora.toLocalDate();

        List<FuncionResponse> todas = funcionService.listar();
        List<SalaResponse> salas = salaService.listar();

        // Días con funciones programadas (de hoy en adelante)
        List<LocalDate> fechasConFunciones = todas.stream()
                .map(f -> f.getFechaHora().toLocalDate())
                .filter(d -> !d.isBefore(hoy))
                .distinct()
                .sorted()
                .limit(MAX_DIAS)
                .toList();

        // Día seleccionado: el pedido; si no, hoy si hay funciones; si no, el primer día disponible
        final LocalDate seleccionada;
        if (fecha != null) {
            seleccionada = fecha;
        } else if (fechasConFunciones.isEmpty() || fechasConFunciones.contains(hoy)) {
            seleccionada = hoy;
        } else {
            seleccionada = fechasConFunciones.get(0);
        }

        TreeSet<LocalDate> fechasSelector = new TreeSet<>(fechasConFunciones);
        fechasSelector.add(seleccionada);
        List<DiaFuncionResponse> dias = fechasSelector.stream().map(d -> aDia(d, hoy)).toList();

        // Una "pantalla" (sala) por bloque, con sus funciones del día
        Map<SalaResponse, List<FuncionResponse>> bloques = new LinkedHashMap<>();
        for (SalaResponse sala : salas) {
            if (salaId != null && !salaId.equals(sala.getId())) {
                continue;
            }
            List<FuncionResponse> delDia = todas.stream()
                    .filter(f -> sala.getId().equals(f.getSalaId()))
                    .filter(f -> f.getFechaHora().toLocalDate().equals(seleccionada))
                    .sorted(Comparator.comparing(FuncionResponse::getFechaHora))
                    .toList();
            if (!delDia.isEmpty()) {
                bloques.put(sala, delDia);
            }
        }

        model.addAttribute("dias", dias);
        model.addAttribute("fechaSeleccionada", seleccionada);
        model.addAttribute("salaId", salaId);
        model.addAttribute("salas", salas);
        model.addAttribute("bloques", bloques);
        model.addAttribute("ahora", ahora);
        model.addAttribute("peliculas", peliculaService.listar());

        if (!model.containsAttribute("abrirModal")) {
            model.addAttribute("abrirModal", false);
        }
    }

    /** Vuelve a la lista conservando el día y la pantalla que se estaban viendo. */
    private String volverALista(LocalDate fecha, Long salaId, RedirectAttributes ra) {
        if (fecha != null) {
            ra.addAttribute("fecha", fecha.toString()); // ISO yyyy-MM-dd (no el formato local)
        }
        if (salaId != null) {
            ra.addAttribute("salaId", salaId);
        }
        return "redirect:/funciones";
    }

    private DiaFuncionResponse aDia(LocalDate d, LocalDate hoy) {
        long dif = ChronoUnit.DAYS.between(hoy, d);
        String etiqueta = dif == 0 ? "Hoy"
                : dif == 1 ? "Mañana"
                : DIAS_SEMANA[d.getDayOfWeek().getValue() % 7];
        return new DiaFuncionResponse(d, etiqueta, d.getDayOfMonth() + " " + MESES[d.getMonthValue() - 1]);
    }

}
