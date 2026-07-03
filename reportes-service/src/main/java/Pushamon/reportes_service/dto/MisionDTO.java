package Pushamon.reportes_service.dto;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MisionDTO {
    private Long id;
    private String nombre;
    private String categoria;
    private Integer dificultad;
    private String recompensa;
    private String descripcion;
    private Boolean completada;
}
