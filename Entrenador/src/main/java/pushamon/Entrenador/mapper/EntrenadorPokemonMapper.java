package pushamon.Entrenador.mapper;

import org.springframework.stereotype.Component;
import pushamon.Entrenador.DTO.EntrenadorPokemonDTO;
import pushamon.Entrenador.model.EntrenadorPokemon;

import java.util.List;

@Component
public class EntrenadorPokemonMapper {

    public EntrenadorPokemonDTO toDTO(EntrenadorPokemon relacion) {
        if (relacion == null) return null;
        EntrenadorPokemonDTO dto = new EntrenadorPokemonDTO();
        dto.setEntrenadorId(relacion.getEntrenadorId());
        dto.setPokemonId(relacion.getPokemonId());
        return dto;
    }

    public List<EntrenadorPokemonDTO> toDTOList(List<EntrenadorPokemon> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}