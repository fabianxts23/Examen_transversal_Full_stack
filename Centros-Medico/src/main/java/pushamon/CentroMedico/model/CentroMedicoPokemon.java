package pushamon.CentroMedico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "centromedico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CentroMedicoPokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del centro médico es obligatorio")
    @Size(min = 2, max = 150, message = "El nombre debe tener entre 2 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(min = 2, max = 100, message = "La ciudad debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String ciudad;

    @NotBlank(message = "El nombre de la enfermera es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre de la enfermera debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre_enfermera", nullable = false, length = 100)
    private String nombreEnfermera;

    @NotNull(message = "La capacidad de camas es obligatoria")
    @Min(value = 1, message = "La capacidad de camas debe ser al menos 1")
    @Column(name = "capacidad_camas")
    private Integer capacidadCamas;

    @NotNull(message = "El costo de curación básica es obligatorio")
    @Min(value = 0, message = "El costo no puede ser negativo")
    @Column(name = "costo_curacion_basica")
    private Integer costoCuracionBasica;


}