package pushamon.pokemon.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrenadorPokemonDTO {
    private String nombre;
    private Integer edad;
    private String ciudadOrigen;
    private Integer nivelEntrenador;
}
