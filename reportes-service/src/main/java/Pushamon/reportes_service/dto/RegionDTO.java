package Pushamon.reportes_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RegionDTO {
    private Long id;
    private String nombre;
    private String climaPredominante;
    private Integer generacion;
    private Integer numeroCiudades;
    private Integer numeroGimnasios;
}
