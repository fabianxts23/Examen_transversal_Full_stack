package pushamon.Region.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RutaDTO {

    private String nombre;
    private String region;
    private Integer dificultad;
    private Integer cantEntrenadores;
    private String descripcionRiesgo;
}
