package Pushamon.Batalla.controller;


import Pushamon.Batalla.DTO.BatallaDTO;
import Pushamon.Batalla.model.Batalla;
import Pushamon.Batalla.service.BatallaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/batalla")
@RequiredArgsConstructor
public class BatallaController {

    private final BatallaService service;

    // CRUD Basico
    @GetMapping
    public ResponseEntity<List<?>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Batalla batalla) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(batalla));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Batalla batalla) {
        return ResponseEntity.ok(service.actualizar(id, batalla));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES ESPECIALIZADOS
    @GetMapping("/lugar/{lugar}")
    public ResponseEntity<List<?>> porLugar(@PathVariable String lugar) {
        return ResponseEntity.ok(service.obtenerPorLugar(lugar));
    }

    @GetMapping("/retador/{retador}")
    public ResponseEntity<List<?>> porRetador(@PathVariable String retador) {
        return ResponseEntity.ok(service.obtenerPorRetador(retador));
    }

    @GetMapping("/retado/{retado}")
    public ResponseEntity<List<?>> porRetado(@PathVariable String retado) {
        return ResponseEntity.ok(service.obtenerPorRetado(retado));
    }

    @GetMapping("/resultado/{resultado}")
    public ResponseEntity<List<?>> porResultado(@PathVariable String resultado) {
        return ResponseEntity.ok(service.obtenerPorResultado(resultado));
    }

    @GetMapping("/fecha")
    public ResponseEntity<List<?>> porRangoFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(service.obtenerPorRangoFecha(inicio, fin));
    }

    @GetMapping("/retador-resultado")
    public ResponseEntity<List<?>> porRetadorYResultado(
            @RequestParam String retador,
            @RequestParam String resultado) {
        return ResponseEntity.ok(service.obtenerPorRetadorYResultado(retador, resultado));
    }

    // DTO
    @GetMapping("/listado")
    public ResponseEntity<List<BatallaDTO>> listadoDTO(@Valid @RequestBody BatallaDTO dto) {
        return ResponseEntity.ok(service.obtenerListadoDTO());
    }
}