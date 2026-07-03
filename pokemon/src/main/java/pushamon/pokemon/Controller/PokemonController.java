package pushamon.pokemon.Controller;

import jakarta.validation.Valid;
import pushamon.pokemon.DTO.PokemonDTO;

import pushamon.pokemon.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pushamon.pokemon.model.Pokemon;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonController {

    private final PokemonService service;

    // CRUD
    @GetMapping
    public ResponseEntity<List<?>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Pokemon pokemon) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(pokemon));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Pokemon pokemon) {
        return ResponseEntity.ok(service.actualizar(id, pokemon));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<?>> porTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(service.obtenerPorTipo(tipo));
    }

    @GetMapping("/tipos")
    public ResponseEntity<List<?>> porTipos(
            @RequestParam String tipo,
            @RequestParam String tipoSecundario) {
        return ResponseEntity.ok(service.obtenerPorTipos(tipo, tipoSecundario));
    }

    @GetMapping("/nivel")
    public ResponseEntity<List<?>> porNivelMinimo(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorNivelMinimo(min));
    }

    @GetMapping("/salud")
    public ResponseEntity<List<?>> porRangoSalud(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoSalud(min, max));
    }

    @GetMapping("/doble-tipo")
    public ResponseEntity<List<?>> conDobleTipo() {
        return ResponseEntity.ok(service.obtenerConDobleTipo());
    }

    // DTO - ruta diferente
    @GetMapping("/listado/dto")
    public ResponseEntity<List<PokemonDTO>> listadoDTO() {
        return ResponseEntity.ok(service.obtenerListadoDTO());
    }

    // Listado normal
    @GetMapping("/listado")
    public ResponseEntity<List<Pokemon>> listado() {
        return ResponseEntity.ok(service.obtenerTodos());
    }
}