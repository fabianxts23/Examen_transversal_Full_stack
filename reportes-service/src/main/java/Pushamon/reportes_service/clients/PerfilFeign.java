package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.PerfilDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "entrenadores-service", path = "api/v1/perfiles")
public interface PerfilFeign {

    @GetMapping("/listado")
    List<PerfilDTO> listadoPerfil();

    @GetMapping("/listado/{id}")
    PerfilDTO buscarPerfilPorId(@PathVariable Long id);
}
