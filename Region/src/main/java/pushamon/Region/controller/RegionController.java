package pushamon.Region.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import pushamon.Region.DTO.RegionDTO;
import pushamon.Region.exception.ErrorResponse;
import pushamon.Region.model.Region;
import pushamon.Region.service.RegionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Regiones",
        description = "Zona de disponibilidad de regiones"
)
@RestController
@RequestMapping("/api/v1/regiones")
@RequiredArgsConstructor // Genera automáticamente el constructor para campos "final"
public class RegionController {

    // Se mantiene una única instancia inyectada limpiamente por constructor
    private final RegionService service;

    @Operation(
            summary = "Listar Regiones",
            description = "Obtiene las regiones guardadas en el sistema"
    )
    @ApiResponse(responseCode = "200", description = "Regiones listadas correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = RegionDTO.class))))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping
    public ResponseEntity<List<?>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @Operation(
            summary = "Buscar Region por ID",
            description = "Obtiene una Region específica según su identificador."
    )
    @ApiResponse(responseCode = "200", description = "Region encontrada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegionDTO.class)))
    @ApiResponse(responseCode = "404", description = "Region no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(
            @Parameter(description = "ID único de la región a consultar", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Region region) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(region));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Region region) {
        return ResponseEntity.ok(service.actualizar(id, region));
    }

    @Operation(
            summary = "Eliminar Region",
            description = "Elimina una Region existente según su identificador."
    )
    @ApiResponse(responseCode = "204", description = "Region de baja correctamente", content = @Content(mediaType = "application/json"))
    @ApiResponse(responseCode = "404", description = "Region no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // REPORTES ESPECIALIZADOS
    @GetMapping("/generacion/{generacion}")
    public ResponseEntity<List<?>> porGeneracion(@PathVariable Integer generacion) {
        return ResponseEntity.ok(service.obtenerPorGeneracion(generacion));
    }

    @GetMapping("/clima/{clima}")
    public ResponseEntity<List<?>> porClima(@PathVariable String clima) {
        return ResponseEntity.ok(service.obtenerPorClima(clima));
    }

    @GetMapping("/gimnasios")
    public ResponseEntity<List<?>> porMinGimnasios(@RequestParam Integer min) {
        return ResponseEntity.ok(service.obtenerPorMinGimnasios(min));
    }

    @GetMapping("/ciudades")
    public ResponseEntity<List<?>> porRangoCiudades(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoCiudades(min, max));
    }

    @GetMapping("/generaciones")
    public ResponseEntity<List<?>> porRangoGeneracion(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return ResponseEntity.ok(service.obtenerPorRangoGeneracion(min, max));
    }

    // DTO
    @GetMapping("/listado")
    public ResponseEntity<List<?>> listadoDTO() {
        return ResponseEntity.ok(service.obtenerListadoDTO());
    }
}