package pushamon.CentroMedico.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CentroMedicoPokemonDTO {

    private String nombre;
    private String ciudad;
    private Integer capacidadCamas;
    private String costoFormateado;
    private Integer costoCuracionBasica;

    public CentroMedicoPokemonDTO(String nombre, String ciudad,
                                  Integer capacidadCamas, Integer costoCuracionBasica) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidadCamas = capacidadCamas;
        this.costoFormateado = costoCuracionBasica + " Pokédolares";
        this.costoCuracionBasica = costoCuracionBasica;
    }
}
