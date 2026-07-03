package pushamon.Entrenador.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "entrenadores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Email(message = "El email debe tener un formato válido")
    @Size(max = 100, message = "El email no puede exceder 100 caracteres")
    @Column(length = 100, unique = true)
    private String email;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 1, message = "La edad debe ser al menos 1 año")
    @Column
    private Integer edad;

    @NotBlank(message = "La ciudad de origen es obligatoria")
    @Size(min = 2, max = 100, message = "La ciudad debe tener entre 2 y 100 caracteres")
    @Column(name = "ciudad_origen", nullable = false, length = 100)
    private String ciudadOrigen;

    @NotNull(message = "El nivel de entrenador es obligatorio")
    @Min(value = 1, message = "El nivel mínimo es 1")
    @Column(name = "nivel_entrenador")
    private Integer nivelEntrenador;


}