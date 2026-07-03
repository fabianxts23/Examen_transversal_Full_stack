package Pushamon.reportes_service.controller;


import Pushamon.reportes_service.clients.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/reportes")
public class ReporteController {

    // ========== CLIENTES FEIGN ==========

    @Autowired
    private BatallaFeign batallaFeign;

    @Autowired
    private CentroMedicoFeign centroMedicoFeign;

    @Autowired
    private MaestroPokemonFeign maestroPokemonFeign;

    @Autowired
    private MisionFeign misionFeign;

    @Autowired
    private PerfilFeign perfilFeign;

    @Autowired
    private PokemonFeign pokemonFeign;

    @Autowired
    private RegionFeign regionFeign;

    @Autowired
    private RutaFeign rutaFeign;

    // ========== BATALLAS ==========

    @GetMapping("/listar-batallas")
    public ResponseEntity<?> listarBatallas() {
        return ResponseEntity.ok(batallaFeign.listadoBatalla());
    }

    @GetMapping("/listar-batallas/{id}")
    public ResponseEntity<?> buscarBatallaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(batallaFeign.buscarBatallaPorId(id));
    }

    // ========== CENTROS MÉDICOS ==========

    @GetMapping("/listar-centros-medicos")
    public ResponseEntity<?> listarCentrosMedicos() {
        return ResponseEntity.ok(centroMedicoFeign.listadoCentroMedico());
    }

    @GetMapping("/listar-centros-medicos/{id}")
    public ResponseEntity<?> buscarCentroMedicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(centroMedicoFeign.buscarCentroMedicoPorId(id));
    }

    // ========== MAESTROS POKÉMON ==========

    @GetMapping("/listar-maestros-pokemon")
    public ResponseEntity<?> listarMaestrosPokemon() {
        return ResponseEntity.ok(maestroPokemonFeign.listadoMaestroPokemon());
    }

    @GetMapping("/listar-maestros-pokemon/{id}")
    public ResponseEntity<?> buscarMaestroPokemonPorId(@PathVariable Long id) {
        return ResponseEntity.ok(maestroPokemonFeign.buscarMaestroPokemonPorId(id));
    }

    // ========== MISIONES ==========

    @GetMapping("/listar-misiones")
    public ResponseEntity<?> listarMisiones() {
        return ResponseEntity.ok(misionFeign.listadoMision());
    }

    @GetMapping("/listar-misiones/{id}")
    public ResponseEntity<?> buscarMisionPorId(@PathVariable Long id) {
        return ResponseEntity.ok(misionFeign.buscarMisionPorId(id));
    }

    // ========== PERFILES ==========

    @GetMapping("/listar-perfiles")
    public ResponseEntity<?> listarPerfiles() {
        return ResponseEntity.ok(perfilFeign.listadoPerfil());
    }

    @GetMapping("/listar-perfiles/{id}")
    public ResponseEntity<?> buscarPerfilPorId(@PathVariable Long id) {
        return ResponseEntity.ok(perfilFeign.buscarPerfilPorId(id));
    }

    // ========== POKÉMON ==========

    @GetMapping("/listar-pokemones")
    public ResponseEntity<?> listarPokemones() {
        return ResponseEntity.ok(pokemonFeign.listadoPokemon());
    }

    @GetMapping("/listar-pokemones/{id}")
    public ResponseEntity<?> buscarPokemonPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pokemonFeign.buscarPokemonPorId(id));
    }

    // ========== REGIONES ==========

    @GetMapping("/listar-regiones")
    public ResponseEntity<?> listarRegiones() {
        return ResponseEntity.ok(regionFeign.listadoRegion());
    }

    @GetMapping("/listar-regiones/{id}")
    public ResponseEntity<?> buscarRegionPorId(@PathVariable Long id) {
        return ResponseEntity.ok(regionFeign.buscarRegionPorId(id));
    }

    // ========== RUTAS ==========

    @GetMapping("/listar-rutas")
    public ResponseEntity<?> listarRutas() {
        return ResponseEntity.ok(rutaFeign.listadoRuta());
    }

    @GetMapping("/listar-rutas/{id}")
    public ResponseEntity<?> buscarRutaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(rutaFeign.buscarRutaPorId(id));
    }
}
