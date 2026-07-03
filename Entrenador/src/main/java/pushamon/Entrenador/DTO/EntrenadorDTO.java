package pushamon.Entrenador.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrenadorDTO {
    private String nombre;
    private Integer edad;
    private String ciudadOrigen;
    private Integer nivelEntrenador;
}