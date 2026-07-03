package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.RegionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "maestros-pokemon-service", path = "api/v1/regiones")
public interface RegionFeign {

    @GetMapping("/listado")
    List<RegionDTO> listadoRegion();

    @GetMapping("/listado/{id}")
    RegionDTO buscarRegionPorId(@PathVariable Long id);
}
