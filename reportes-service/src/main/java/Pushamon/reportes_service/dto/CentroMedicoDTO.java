package Pushamon.reportes_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CentroMedicoDTO {
    private Long id;
    private String nombre;
    private String ciudad;
    private String nombreEnfermera;
    private Integer capacidadCamas;
    private Integer costoCuracionBasica;
}
