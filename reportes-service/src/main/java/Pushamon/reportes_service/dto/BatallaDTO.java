package Pushamon.reportes_service.dto;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BatallaDTO {
    private Long id;
    private String fechaBatalla;
    private String lugar;
    private String entrenadorRetadorId;
    private String entrenadorRetadoId;
    private String resultado;
}
