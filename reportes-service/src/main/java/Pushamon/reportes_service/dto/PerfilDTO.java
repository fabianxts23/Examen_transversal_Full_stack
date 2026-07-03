package Pushamon.reportes_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PerfilDTO {
    private Long id;
    private String nombre;
    private Integer edad;
    private Integer cantPokemon;
    private Integer nivelEntrenador;
    private String biografia;
}
