package Pushamon.Batalla.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDate;

@Entity
@Table(name = "batalla")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Batalla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de batalla es obligatoria")
    @PastOrPresent(message = "La fecha no puede ser futura")
    @Column(name = "fecha_batalla")
    private LocalDate fechaBatalla;

    @NotBlank(message = "El lugar es obligatorio")
    @Size(min = 2, max = 150, message = "El lugar debe tener entre 2 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String lugar;

    @NotBlank(message = "El ID del retador es obligatorio")
    @Column(name = "entrenador_retador_id", nullable = false)
    private String entrenadorRetadorId;

    @NotBlank(message = "El ID del retado es obligatorio")
    @Column(name = "entrenador_retado_id", nullable = false)
    private String entrenadorRetadoId;

    @NotBlank(message = "El resultado es obligatorio")
    @Size(max = 50, message = "El resultado no puede exceder 50 caracteres")
    @Column(nullable = false, length = 50)
    private String resultado;
}