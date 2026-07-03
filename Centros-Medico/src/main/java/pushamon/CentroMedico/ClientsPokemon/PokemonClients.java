package pushamon.CentroMedico.ClientsPokemon;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pokemon")
public interface PokemonClients {
    @GetMapping("/api/v1/pokemon/{id}")
    Object obtenerpokemon(@PathVariable Long id);
}
