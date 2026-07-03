package pushamon.CentroMedico.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PokemonDTO {

    private String nombre;
    private String tipoCompleto;
    private Integer nivel;
    private Integer puntosSalud;
}

