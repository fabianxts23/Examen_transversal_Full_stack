package pushamon.Region.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegionDTO {

    private String nombre;
    private String climaPredominante;
    private Integer generacion;
    private Integer totalLugares;

    public RegionDTO(String nombre, String climaPredominante, Integer generacion,
                     Integer numeroCiudades, Integer numeroGimnasios) {
        this.nombre = nombre;
        this.climaPredominante = climaPredominante;
        this.generacion = generacion;
        this.totalLugares = (numeroCiudades != null ? numeroCiudades : 0) +
                (numeroGimnasios != null ? numeroGimnasios : 0);
    }
}