package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.RutaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "maestros-pokemon-service", path = "api/v1/rutas")
public interface RutaFeign {

    @GetMapping("/listado")
    List<RutaDTO> listadoRuta();

    @GetMapping("/listado/{id}")
    RutaDTO buscarRutaPorId(@PathVariable Long id);
}
