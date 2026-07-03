package pushamon.pokemon.controller;

import pushamon.pokemon.Controller.PokemonController;
import pushamon.pokemon.DTO.PokemonDTO;
import pushamon.pokemon.model.Pokemon;
import pushamon.pokemon.service.PokemonService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas en la capa Controller de Pokémon (Modo Standalone)")
class PokemonControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PokemonService pokemonService;

    private Pokemon pokemon;
    private Pokemon pokemonSinId;

    // JSON estático para simular peticiones POST/PUT sin depender de ObjectMapper externo
    private final String pokemonJson = "{\"id\":1,\"nombre\":\"Pikachu\",\"tipo\":\"Eléctrico\",\"tipoSecundario\":null,\"nivel\":25,\"puntosSalud\":60}";

    @BeforeEach
    void setUp() {
        // Inicialización manual del controlador para desacoplarlo del contexto de Spring
        PokemonController controller = new PokemonController(pokemonService);
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        pokemon = new Pokemon(1L, "Pikachu", "Eléctrico", null, 25, 60);
        pokemonSinId = new Pokemon(null, "Pikachu", "Eléctrico", null, 25, 60);
    }

    @Test
    @DisplayName("GET /api/v1/pokemon - Debería retornar 200 OK y la lista de todos los Pokémon")
    public void testEndpointObtenerTodos() throws Exception {
        // Arrange
        when(pokemonService.obtenerTodos()).thenReturn((List) List.of(pokemon));

        // Act & Assert
        mockMvc.perform(get("/api/v1/pokemon"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Pikachu"))
                .andExpect(jsonPath("$[0].tipo").value("Eléctrico"))
                .andExpect(jsonPath("$[0].nivel").value(25))
                .andExpect(jsonPath("$[0].puntosSalud").value(60));
    }

    @Test
    @DisplayName("GET /api/v1/pokemon/{id} - Debería retornar 200 OK y el Pokémon encontrado")
    public void testEndpointObtenerPorId() throws Exception {
        // Arrange
        when(pokemonService.obtenerPorId(1L)).thenReturn(pokemon);

        // Act & Assert
        mockMvc.perform(get("/api/v1/pokemon/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Pikachu"))
                .andExpect(jsonPath("$.tipo").value("Eléctrico"));
    }

    @Test
    @DisplayName("POST /api/v1/pokemon - Debería retornar 201 CREATED y el Pokémon creado")
    public void testEndpointCrear() throws Exception {
        // Arrange
        when(pokemonService.crear(any(Pokemon.class))).thenReturn(pokemon);

        // Act & Assert
        mockMvc.perform(post("/api/v1/pokemon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pokemonJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Pikachu"));
    }

    @Test
    @DisplayName("PUT /api/v1/pokemon/{id} - Debería retornar 200 OK y el Pokémon actualizado")
    public void testEndpointActualizar() throws Exception {
        // Arrange
        when(pokemonService.actualizar(eq(1L), any(Pokemon.class))).thenReturn(pokemon);

        // Act & Assert
        mockMvc.perform(put("/api/v1/pokemon/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pokemonJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Pikachu"));
    }

    @Test
    @DisplayName("DELETE /api/v1/pokemon/{id} - Debería retornar 204 NO CONTENT")
    public void testEndpointEliminar() throws Exception {
        // Arrange
        doNothing().when(pokemonService).eliminar(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/v1/pokemon/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/v1/pokemon/salud - Debería retornar 200 OK y filtrar por rango de salud")
    public void testEndpointPorRangoSalud() throws Exception {
        // Arrange
        when(pokemonService.obtenerPorRangoSalud(10, 100)).thenReturn((List) List.of(pokemon));

        // Act & Assert
        mockMvc.perform(get("/api/v1/pokemon/salud")
                        .param("min", "10")
                        .param("max", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Pikachu"));
    }

    @Test
    @DisplayName("GET /api/v1/pokemon/listado/dto - Debería retornar 200 OK y la lista mapeada a DTO")
    public void testEndpointListadoDTO() throws Exception {
        // Arrange
        PokemonDTO dto = new PokemonDTO("Pikachu", "Eléctrico", 25, 60);
        when(pokemonService.obtenerListadoDTO()).thenReturn(List.of(dto));

        // Act & Assert
        mockMvc.perform(get("/api/v1/pokemon/listado/dto"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Pikachu"))
                .andExpect(jsonPath("$[0].tipoCompleto").value("Eléctrico"));
    }
}