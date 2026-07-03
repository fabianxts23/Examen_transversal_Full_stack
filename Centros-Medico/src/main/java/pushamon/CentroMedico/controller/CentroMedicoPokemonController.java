package pushamon.CentroMedico.controller;
import pushamon.CentroMedico.DTO.CentroMedicoPokemonDTO;
import pushamon.CentroMedico.model.CentroMedicoPokemon;
import pushamon.CentroMedico.service.CentroMedicoPokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/centrosmedicos")
@RequiredArgsConstructor
public class CentroMedicoPokemonController {

    private final CentroMedicoPokemonService service;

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
    public ResponseEntity<?> crear(@RequestBody CentroMedicoPokemon centro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(centro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody CentroMedicoPokemon centro) {
        return ResponseEntity.ok(service.actualizar(id, centro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES ESPECIALIZADOS
    @GetMapping("/ciudad/{ciudad}")
    public ResponseEntity<List<?>> porCiudad(@PathVariable String ciudad) {
        return ResponseEntity.ok(service.obtenerPorCiudad(ciudad));
    }

    @GetMapping("/enfermera/{nombre}")
    public ResponseEntity<List<?>> porEnfermera(@PathVariable String nombre) {
        return ResponseEntity.ok(service.obtenerPorEnfermera(nombre));
    }

    @GetMapping("/capacidad")
    public ResponseEntity<List<?>> porMinCapacidad(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorMinCapacidad(min));
    }

    @GetMapping("/costo")
    public ResponseEntity<List<?>> porMaxCosto(@RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorMaxCosto(max));
    }

    @GetMapping("/rango-costo")
    public ResponseEntity<List<?>> porRangoCosto(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoCosto(min, max));
    }

    // DTO
    @GetMapping("/listado")
    public ResponseEntity<CentroMedicoPokemonDTO> listadoDTO() {
        List<CentroMedicoPokemonDTO> listado = service.obtenerTodos().stream()
                .map(c -> new CentroMedicoPokemonDTO(
                        listadoDTO().getBody().getNombre(),
                        listadoDTO().getBody().getCiudad(),
                        listadoDTO().getBody().getCapacidadCamas(),
                        listadoDTO().getBody().getCostoFormateado(),
                        listadoDTO().getBody().getCostoCuracionBasica()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok((CentroMedicoPokemonDTO) listado);
    }
}