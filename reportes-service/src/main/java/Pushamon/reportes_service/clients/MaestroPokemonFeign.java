package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.MaestroPokemonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "maestros-pokemon-service", path = "api/v1/maestros")
public interface MaestroPokemonFeign {

    @GetMapping("/listado")
    List<MaestroPokemonDTO> listadoMaestroPokemon();

    @GetMapping("/listado/{id}")
    MaestroPokemonDTO buscarMaestroPokemonPorId(@PathVariable Long id);
}
