package pushamon.Entrenador.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "entrenadores_pokemon")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrenadorPokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El ID del entrenador es obligatorio")
    @Min(value = 1, message = "El ID del entrenador debe ser mayor a 0")
    @Column(name = "entrenador_id", nullable = false)
    private Long entrenadorId;

    @NotNull(message = "El ID del pokemon es obligatorio")
    @Min(value = 1, message = "El ID del pokemon debe ser mayor a 0")
    @Column(name = "pokemon_id", nullable = false)
    private Long pokemonId;
}