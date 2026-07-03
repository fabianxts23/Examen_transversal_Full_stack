package Pushamon.Mision.controller;

import Pushamon.Mision.DTO.MisionDTO;
import Pushamon.Mision.model.Mision;
import Pushamon.Mision.service.MisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/misiones")
@RequiredArgsConstructor
public class MisionController {

    private final MisionService service;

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
    public ResponseEntity<?> crear(@RequestBody Mision mision) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(mision));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Mision mision) {
        return ResponseEntity.ok(service.actualizar(id, mision));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES ESPECIALIZADOS
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<?>> porCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(service.obtenerPorCategoria(categoria));
    }

    @GetMapping("/completadas")
    public ResponseEntity<List<?>> completadas() {
        return ResponseEntity.ok(service.obtenerCompletadas());
    }

    @GetMapping("/pendientes")
    public ResponseEntity<List<?>> pendientes() {
        return ResponseEntity.ok(service.obtenerPendientes());
    }

    @GetMapping("/dificultad")
    public ResponseEntity<List<?>> porMinDificultad(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorMinDificultad(min));
    }

    @GetMapping("/rango-dificultad")
    public ResponseEntity<List<?>> porRangoDificultad(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoDificultad(min, max));
    }

    @GetMapping("/recompensa")
    public ResponseEntity<List<?>> porRecompensa(@RequestParam String texto) {
        return ResponseEntity.ok(service.obtenerPorRecompensa(texto));
    }

    // DTO
    @GetMapping("/listado")
    public ResponseEntity<List<MisionDTO>> listadoDTO() {
        return ResponseEntity.ok(service.obtenerListadoDTO());
    }
}