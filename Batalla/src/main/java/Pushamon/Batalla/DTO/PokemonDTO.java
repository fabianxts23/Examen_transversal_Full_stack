package Pushamon.Batalla.DTO;

import lombok.Data;


@Data

public class PokemonDTO {

    private String nombre;
    private String tipoCompleto;
    private Integer nivel;
    private Integer puntosSalud;
}
