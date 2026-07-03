package pushamon.Region.repository;
import pushamon.Region.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {
    List<Region> findByGeneracion(Integer generacion);

    List<Region> findByClimaPredominante(String clima);

    @Query("SELECT r FROM Region r WHERE r.numeroGimnasios >= ?1")
    List<Region> findByMinGimnasios(Integer minGimnasios);

    @Query("SELECT r FROM Region r WHERE r.numeroCiudades BETWEEN ?1 AND ?2")
    List<Region> findByRangoCiudades(Integer min, Integer max);

    @Query("SELECT r FROM Region r WHERE r.generacion BETWEEN ?1 AND ?2")
    List<Region> findByRangoGeneracion(Integer min, Integer max);
}
