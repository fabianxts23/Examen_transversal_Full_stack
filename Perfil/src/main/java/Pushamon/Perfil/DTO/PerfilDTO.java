package Pushamon.Perfil.DTO;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class PerfilDTO {

    private String nombre;
    private Integer edad;
    private Integer cantPokemon;
    private Integer nivelEntrenador;
    private String resumen;

    public PerfilDTO(String nombre, Integer edad, Integer cantPokemon,
                     Integer nivelEntrenador, String biografia) {
        this.nombre = nombre;
        this.edad = edad;
        this.cantPokemon = cantPokemon;
        this.nivelEntrenador = nivelEntrenador;
        this.resumen = biografia != null && biografia.length() > 50
                ? biografia.substring(0, 50) + "..."
                : biografia;
    }
}