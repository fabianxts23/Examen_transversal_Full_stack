package Pushamon.reportes_service.dto;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MaestroPokemonDTO {
    private Long id;
    private String nombre;
    private String especialidad;
    private Integer medallasObtenidas;
    private Integer nivelExperiencia;
    private Boolean esCampeonRegional;
    private String fechaIngresoLiga;
    private String region;
}
