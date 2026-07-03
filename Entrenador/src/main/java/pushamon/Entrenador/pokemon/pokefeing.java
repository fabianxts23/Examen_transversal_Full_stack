package pushamon.Entrenador.pokemon;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pushamon.Entrenador.DTO.EntrenadorPokemonDTO;

@FeignClient(name = "entrenador-service",url = "http://localhost:8090/api/v1/entrenadores")
public interface pokefeing {
    @GetMapping("/{id}")
    EntrenadorPokemonDTO obtenerPorId(@PathVariable Long id);
}
