package Pushamon.Batalla.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatallaDTO {

    private LocalDate fechaBatalla;
    private String lugar;
    private String entrenadorRetadorNombre;  // Nombre real desde Feign
    private String entrenadorRetadoNombre;   // Nombre real desde Feign
    private String enfrentamiento;
    private String resultado;

    // Constructor que arma los nombres
    public BatallaDTO(LocalDate fechaBatalla, String lugar,
                      String nombreRetador, String nombreRetado, String resultado) {
        this.fechaBatalla = fechaBatalla;
        this.lugar = lugar;
        this.entrenadorRetadorNombre = nombreRetador;
        this.entrenadorRetadoNombre = nombreRetado;
        this.enfrentamiento = nombreRetador + " VS " + nombreRetado;
        this.resultado = resultado;
    }
}