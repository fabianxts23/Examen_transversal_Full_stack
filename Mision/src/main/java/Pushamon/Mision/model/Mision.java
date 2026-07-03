package Pushamon.Mision.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "mision")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder los 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 50, message = "La categoría no puede exceder los 50 caracteres")
    @Pattern(regexp = "Captura|Entrega|Exploracion|Combate",
            message = "La categoría debe ser: Captura, Entrega, Exploracion o Combate")
    @Column(nullable = false, length = 50)
    private String categoria;

    @NotNull(message = "La dificultad es obligatoria")
    @Min(value = 1, message = "La dificultad mínima es 1")
    @Max(value = 10, message = "La dificultad máxima es 10")
    @Column(nullable = false)
    private Integer dificultad;

    @NotBlank(message = "La recompensa es obligatoria")
    @Size(max = 200, message = "La recompensa no puede exceder los 200 caracteres")
    @Column(nullable = false, length = 200)
    private String recompensa;

    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    @Column(length = 500)
    private String descripcion;

    @NotNull(message = "El estado de completada es obligatorio")
    @Column
    private Boolean completada = false;
}