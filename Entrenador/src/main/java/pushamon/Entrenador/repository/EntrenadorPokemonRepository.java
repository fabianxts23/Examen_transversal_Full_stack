package pushamon.Entrenador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pushamon.Entrenador.model.EntrenadorPokemon;

public interface EntrenadorPokemonRepository extends JpaRepository<EntrenadorPokemon, Long> {
}