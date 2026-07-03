package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.BatallaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "entrenadores-service", path = "api/v1/batallas")
public interface BatallaFeign {

    @GetMapping("/listado")
    List<BatallaDTO> listadoBatalla();

    @GetMapping("/listado/{id}")
    BatallaDTO buscarBatallaPorId(@PathVariable Long id);
}
