package pushamon.pokemon.mapper;



import org.springframework.stereotype.Component;
import pushamon.pokemon.DTO.PokemonDTO;
import pushamon.pokemon.model.Pokemon;

import java.util.List;

@Component
public class PokemonMapper {

    public PokemonDTO toDTO(Pokemon pokemon) {
        if (pokemon == null) return null;
        PokemonDTO dto = new PokemonDTO();
        dto.setNombre(pokemon.getNombre());
        dto.setTipoCompleto(pokemon.getTipoSecundario() != null
                ? pokemon.getTipo() + "/" + pokemon.getTipoSecundario()
                : pokemon.getTipo());
        dto.setNivel(pokemon.getNivel());
        dto.setPuntosSalud(pokemon.getPuntosSalud());
        return dto;
    }

    public List<PokemonDTO> toDTOList(List<Pokemon> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}