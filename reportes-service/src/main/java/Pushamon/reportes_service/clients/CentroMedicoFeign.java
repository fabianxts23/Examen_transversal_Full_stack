package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.CentroMedicoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "entrenadores-service", path = "api/v1/centros-medicos")
public interface CentroMedicoFeign {

    @GetMapping("/listado")
    List<CentroMedicoDTO> listadoCentroMedico();

    @GetMapping("/listado/{id}")
    CentroMedicoDTO buscarCentroMedicoPorId(@PathVariable Long id);
}
