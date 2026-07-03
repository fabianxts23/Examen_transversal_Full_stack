package pushamon.pokemon.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pokemon")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 50, message = "El tipo no puede exceder los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String tipo;

    @Size(max = 50, message = "El tipo secundario no puede exceder los 50 caracteres")
    @Column(length = 50)
    private String tipoSecundario;

    @NotNull(message = "El nivel es obligatorio")
    @Min(value = 1, message = "El nivel mínimo es 1")
    @Max(value = 100, message = "El nivel máximo es 100")
    @Column(nullable = false)
    private Integer nivel;

    @NotNull(message = "Los puntos de salud son obligatorios")
    @Min(value = 1, message = "Los puntos de salud mínimos son 1")
    @Column(name = "puntos_salud", nullable = false)
    private Integer puntosSalud;
}