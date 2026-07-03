package Pushamon.Perfil.controller;

import Pushamon.Perfil.DTO.PerfilDTO;
import Pushamon.Perfil.model.Perfil;
import Pushamon.Perfil.service.PerfilService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/perfiles")
@RequiredArgsConstructor
public class PerfilController {

    private final PerfilService service;

    // CRUD Basico
    @GetMapping
    public ResponseEntity<List<?>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Perfil> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Perfil> crear(@RequestBody Perfil perfil) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(perfil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Perfil> actualizar(
            @PathVariable Long id,
            @RequestBody Perfil perfil) {
        return ResponseEntity.ok(service.actualizar(id, perfil));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES ESPECIALIZADOS
    @GetMapping("/nombre")
    public ResponseEntity<List<?>> porNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(service.obtenerPorNombre(nombre));
    }

    @GetMapping("/edad")
    public ResponseEntity<List<?>> porRangoEdad(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoEdad(min, max));
    }

    @GetMapping("/pokemon")
    public ResponseEntity<List<?>> porMinPokemon(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorMinPokemon(min));
    }

    @GetMapping("/nivel")
    public ResponseEntity<List<?>> porMinNivel(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorMinNivel(min));
    }

    @GetMapping("/rango-nivel")
    public ResponseEntity<List<?>> porRangoNivel(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoNivel(min, max));
    }

    // DTO
    @GetMapping("/listado")
    public ResponseEntity<List<PerfilDTO>> listadoDTO() {
        return ResponseEntity.ok(service.obtenerListadoDTO());
    }
}