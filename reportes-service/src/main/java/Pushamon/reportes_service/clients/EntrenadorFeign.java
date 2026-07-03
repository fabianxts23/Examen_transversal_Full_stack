package Pushamon.reportes_service.clients;


import Pushamon.reportes_service.dto.EntrenadorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "entrenador-service",      // ← Nombre en Eureka
        contextId = "entrenadorFeign",  // ← Identificador único
        path = "api/v1/entrenador"        // ← Path base del controller
)
public interface EntrenadorFeign {

    @GetMapping("/listado")             // ← GET /api/v1/entrenadores/listado
    List<EntrenadorDTO> listadoEntrenador();

    @GetMapping("/listado/{id}")        // ← GET /api/v1/entrenadores/listado/{id}
    EntrenadorDTO buscarEntrenadorPorId(@PathVariable Long id);
}
