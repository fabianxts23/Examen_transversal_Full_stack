package pushamon.Entrenador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pushamon.Entrenador.model.Entrenador;

import java.util.List;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    List<Entrenador> findByCiudadOrigen(String ciudadOrigen);

    List<Entrenador> findByNivelEntrenadorGreaterThanEqual(Integer nivel);

    List<Entrenador> findByEdadBetween(Integer min, Integer max);

    List<Entrenador> findByNivelEntrenadorBetween(Integer min, Integer max);
}