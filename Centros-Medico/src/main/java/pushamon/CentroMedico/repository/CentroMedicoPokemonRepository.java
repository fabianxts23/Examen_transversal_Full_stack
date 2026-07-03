package pushamon.CentroMedico.repository;

import pushamon.CentroMedico.model.CentroMedicoPokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CentroMedicoPokemonRepository extends JpaRepository<CentroMedicoPokemon, Long> {

    List<CentroMedicoPokemon> findByCiudad(String ciudad);

    List<CentroMedicoPokemon> findByNombreEnfermera(String nombreEnfermera);

    @Query("SELECT c FROM CentroMedicoPokemon c WHERE c.capacidadCamas >= ?1")
    List<CentroMedicoPokemon> findByMinCapacidad(Integer minCapacidad);

    @Query("SELECT c FROM CentroMedicoPokemon c WHERE c.costoCuracionBasica <= ?1")
    List<CentroMedicoPokemon> findByMaxCosto(Integer maxCosto);

    @Query("SELECT c FROM CentroMedicoPokemon c WHERE c.costoCuracionBasica BETWEEN ?1 AND ?2")
    List<CentroMedicoPokemon> findByRangoCosto(Integer min, Integer max);
}
