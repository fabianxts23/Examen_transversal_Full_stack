package Pushamon.Mision.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MisionDTO {

    private String nombre;
    private String categoria;
    private Integer dificultad;
    private String recompensa;
    private String estado;

    public MisionDTO(String nombre, String categoria, Integer dificultad,
                     String recompensa, Boolean completada) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.dificultad = dificultad;
        this.recompensa = recompensa;
        this.estado = completada != null && completada ? "COMPLETADA" : "PENDIENTE";
    }
}