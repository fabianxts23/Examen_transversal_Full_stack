package Pushamon.Perfil.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "perfiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Min(value = 1, message = "La edad mínima es 1 año")
    @Max(value = 120, message = "La edad máxima es 120 años")
    @Column
    private Integer edad;

    @Min(value = 0, message = "La cantidad de Pokémon no puede ser negativa")
    @Column(name = "cant_pokemon")
    private Integer cantPokemon;

    @Min(value = 1, message = "El nivel mínimo de entrenador es 1")
    @Max(value = 100, message = "El nivel máximo de entrenador es 100")
    @Column(name = "nivel_entrenador")
    private Integer nivelEntrenador;

    @Size(max = 300, message = "La biografía no puede exceder los 300 caracteres")
    @Column(length = 300)
    private String biografia;
}