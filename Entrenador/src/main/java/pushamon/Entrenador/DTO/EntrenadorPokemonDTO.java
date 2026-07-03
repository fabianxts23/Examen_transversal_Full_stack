package pushamon.Entrenador.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrenadorPokemonDTO {
    private Long entrenadorId;
    private Long pokemonId;
}