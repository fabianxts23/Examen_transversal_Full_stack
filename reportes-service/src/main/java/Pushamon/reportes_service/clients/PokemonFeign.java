package Pushamon.reportes_service.clients;
import Pushamon.reportes_service.dto.PokemonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "pokemon-service",           // ← Nombre en Eureka
        path = "api/v1/pokemones"           // ← Path base del controller
)
public interface PokemonFeign {

    @GetMapping("/listado")             // ← GET /api/v1/pokemones/listado
    List<PokemonDTO> listadoPokemon();

    @GetMapping("/listado/{id}")        // ← GET /api/v1/pokemones/listado/{id}
    PokemonDTO buscarPokemonPorId(@PathVariable Long id);
}
