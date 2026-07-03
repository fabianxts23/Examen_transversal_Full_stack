package pushamon.pokemon.DTO;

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

    public PokemonDTO(String nombre, String tipo, String tipoSecundario,
                      Integer nivel, Integer puntosSalud) {
        this.nombre = nombre;
        this.tipoCompleto = tipoSecundario != null
                ? tipo + "/" + tipoSecundario
                : tipo;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
    }
}