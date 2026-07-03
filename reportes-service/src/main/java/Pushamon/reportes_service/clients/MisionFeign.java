package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.MisionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "entrenadores-service", path = "api/v1/misiones")
public interface MisionFeign {

    @GetMapping("/listado")
    List<MisionDTO> listadoMision();

    @GetMapping("/listado/{id}")
    MisionDTO buscarMisionPorId(@PathVariable Long id);
}
