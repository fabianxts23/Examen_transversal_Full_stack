package Pushamon.Batalla.ClientsPokemon;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pokemon")
public interface ClientPokemon{
// referencia al otro con feing
    @GetMapping("/api/v1/pokemon/{id}")
    Object obtenerpokemon(@PathVariable Long id);
}
