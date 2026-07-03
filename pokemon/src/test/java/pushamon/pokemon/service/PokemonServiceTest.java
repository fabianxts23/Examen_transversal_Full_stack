package pushamon.pokemon.service;

import pushamon.pokemon.DTO.PokemonDTO;
import pushamon.pokemon.model.Pokemon;
import pushamon.pokemon.repository.PokemonRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias para PokemonService")
public class PokemonServiceTest {

    @Mock
    private PokemonRepository repository;

    private PokemonService service;

    private Pokemon pokemon;

    @BeforeEach
    public void setUp() {
        // Inicialización manual robusta, inmune a fallos de escaneo de Spring
        service = new PokemonService(repository);

        pokemon = new Pokemon(
                1L,
                "Pikachu",
                "Eléctrico",
                null,
                25,
                60
        );
    }

    @Test
    @DisplayName("Debe listar todos los pokémons correctamente")
    public void obtenerTodos_deberiaRetornarListaDePokemons() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(pokemon));

        // Act
        List<Pokemon> resultado = service.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Pikachu", resultado.get(0).getNombre());

        verify(repository).findAll();
    }

    @Test
    @DisplayName("Debe buscar un pokémon por ID cuando existe")
    public void obtenerPorId_cuandoExiste_deberiaRetornarPokemon() {
        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.of(pokemon));

        // Act
        Pokemon resultado = service.obtenerPorId(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Pikachu", resultado.getNombre());

        verify(repository).findById(1L);
    }

    @Test
    @DisplayName("Debe lanzar RuntimeException cuando el pokémon no existe")
    public void obtenerPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.obtenerPorId(99L)
        );

        assertEquals("Pokemon no encontrado", exception.getMessage());

        verify(repository).findById(99L);
    }

    @Test
    @DisplayName("Debe guardar un pokémon correctamente")
    public void crear_deberiaGuardarYRetornarPokemon() {
        // Arrange
        when(repository.save(pokemon)).thenReturn(pokemon);

        // Act
        Pokemon resultado = service.crear(pokemon);

        // Assert
        assertNotNull(resultado);
        assertEquals("Pikachu", resultado.getNombre());

        verify(repository).save(pokemon);
    }

    @Test
    @DisplayName("Debe actualizar los datos de un pokémon existente")
    public void actualizar_deberiaModificarYGuardarPokemon() {
        // Arrange
        Pokemon pokemonActualizado = new Pokemon(1L, "Raichu", "Eléctrico", null, 30, 80);

        when(repository.findById(1L)).thenReturn(Optional.of(pokemon));
        when(repository.save(pokemon)).thenReturn(pokemon);

        // Act
        Pokemon resultado = service.actualizar(1L, pokemonActualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals("Raichu", resultado.getNombre());
        assertEquals(30, resultado.getNivel());

        verify(repository).findById(1L);
        verify(repository).save(pokemon);
    }

    @Test
    @DisplayName("Debe eliminar un pokémon por ID correctamente")
    public void eliminar_deberiaEliminarPokemonPorId() {
        // Act
        service.eliminar(1L);

        // Assert
        verify(repository).deleteById(1L);
    }

    @Test
    @DisplayName("Debe transformar el listado a DTO aplicando la lógica de negocio")
    public void obtenerListadoDTO_deberiaRetornarListaDeDTOs() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(pokemon));

        // Act
        List<PokemonDTO> resultado = service.obtenerListadoDTO();

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Pikachu", resultado.get(0).getNombre());
        assertEquals("Eléctrico", resultado.get(0).getTipoCompleto());

        verify(repository).findAll();
    }
}
