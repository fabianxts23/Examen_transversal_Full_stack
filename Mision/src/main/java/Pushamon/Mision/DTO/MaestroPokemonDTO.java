package Pushamon.Mision.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaestroPokemonDTO {
    private Boolean campeon;
    private String apodo;
    private String especialidad;
    private Integer medallasObtenidas;
    private String region;

}
