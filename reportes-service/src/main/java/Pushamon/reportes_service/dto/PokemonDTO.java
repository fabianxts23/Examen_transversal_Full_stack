package Pushamon.reportes_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor    // ← OBLIGATORIO para Feign (Jackson lo necesita)
public class PokemonDTO {
   private Long id;
   private String nombre;
   private String tipo;
   private String tipoSecundario;
   private Integer nivel;
   private Integer puntosSalud;
}
