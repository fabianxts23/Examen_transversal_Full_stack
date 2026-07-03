package Pushamon.reportes_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor    // ← OBLIGATORIO para Feign
public class EntrenadorDTO {
   private Long id;
   private String nombre;
   private Integer edad;
   private String ciudadOrigen;
   private Integer nivelEntrenador;
}
