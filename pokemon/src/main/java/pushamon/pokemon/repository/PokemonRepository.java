package pushamon.pokemon.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pushamon.pokemon.model.Pokemon;

import java.util.List;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    List<Pokemon> findByTipo(String tipo);

    List<Pokemon> findByTipoAndTipoSecundario(String tipo, String tipoSecundario);

    List<Pokemon> findByNivelGreaterThanEqual(Integer nivel);

    @Query("SELECT p FROM Pokemon p WHERE p.puntosSalud BETWEEN ?1 AND ?2")
    List<Pokemon> findByRangoSalud(Integer min, Integer max);

    @Query("SELECT p FROM Pokemon p WHERE p.tipoSecundario IS NOT NULL")
    List<Pokemon> findConDobleTipo();
}
