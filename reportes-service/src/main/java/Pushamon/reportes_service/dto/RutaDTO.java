package Pushamon.reportes_service.dto;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RutaDTO {
    private Long id;
    private String nombre;
    private String region;
    private Integer dificultad;
    private Integer cantEntrenadores;
}
