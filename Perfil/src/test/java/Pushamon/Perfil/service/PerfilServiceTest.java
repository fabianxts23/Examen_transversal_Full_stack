package Pushamon.Perfil.service;

import Pushamon.Perfil.DTO.PerfilDTO;
import Pushamon.Perfil.model.Perfil;
import Pushamon.Perfil.repository.PerfilRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias para PerfilService")
public class PerfilServiceTest {

    @Mock
    private PerfilRepository repository;

    @InjectMocks
    private PerfilService service;

    private Perfil perfil;

    @BeforeEach
    public void setUp() {
        // Uso de tu anotación @Builder para una construcción limpia
        perfil = Perfil.builder()
                .id(1L)
                .nombre("Ash Ketchum")
                .edad(10)
                .cantPokemon(6)
                .nivelEntrenador(50)
                .biografia("Entrenador de Pueblo Paleta con la meta de ser un Maestro Pokémon.")
                .build();
    }

    @Test
    @DisplayName("Debe listar todos los perfiles correctamente")
    public void obtenerTodos_deberiaRetornarListaDePerfiles() {
        when(repository.findAll()).thenReturn(List.of(perfil));

        List<?> resultado = service.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(repository).findAll();
    }

    @Test
    @DisplayName("Debe buscar un perfil por ID cuando existe")
    public void obtenerPorId_cuandoExiste_deberiaRetornarPerfil() {
        when(repository.findById(1L)).thenReturn(Optional.of(perfil));

        Perfil resultado = service.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Ash Ketchum", resultado.getNombre());
        verify(repository).findById(1L);
    }

    @Test
    @DisplayName("Debe lanzar RuntimeException cuando el perfil no existe")
    public void obtenerPorId_cuandoNoExiste_deberiaLanzarExcepcion() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.obtenerPorId(99L)
        );

        assertEquals("Perfil no encontrado con id: 99", exception.getMessage());
        verify(repository).findById(99L);
    }

    @Test
    @DisplayName("Debe guardar un perfil correctamente")
    public void crear_deberiaGuardarYRetornarPerfil() {
        when(repository.save(perfil)).thenReturn(perfil);

        Perfil resultado = service.crear(perfil);

        assertNotNull(resultado);
        assertEquals("Ash Ketchum", resultado.getNombre());
        verify(repository).save(perfil);
    }

    @Test
    @DisplayName("Debe actualizar los datos de un perfil existente")
    public void actualizar_deberiaModificarYGuardarPerfil() {
        Perfil perfilActualizado = Perfil.builder()
                .nombre("Red")
                .edad(16)
                .cantPokemon(150)
                .nivelEntrenador(99)
                .biografia("Campeón legendario.")
                .build();

        when(repository.findById(1L)).thenReturn(Optional.of(perfil));
        when(repository.save(perfil)).thenReturn(perfil);

        Perfil resultado = service.actualizar(1L, perfilActualizado);

        assertNotNull(resultado);
        assertEquals("Red", resultado.getNombre());
        assertEquals(16, resultado.getEdad());
        verify(repository).findById(1L);
        verify(repository).save(perfil);
    }

    @Test
    @DisplayName("Debe eliminar un perfil por ID cuando existe")
    public void eliminar_deberiaEliminarPerfilExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(perfil));
        doNothing().when(repository).delete(perfil);

        service.eliminar(1L);

        verify(repository).findById(1L);
        verify(repository).delete(perfil);
    }

    @Test
    @DisplayName("Debe transformar los perfiles a DTO aplicando el recorte de biografía")
    public void obtenerListadoDTO_deberiaRetornarListaDeDTOsConResumen() {
        when(repository.findAll()).thenReturn(List.of(perfil));

        List<PerfilDTO> resultado = service.obtenerListadoDTO();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Ash Ketchum", resultado.get(0).getNombre());
        assertTrue(resultado.get(0).getResumen().endsWith("..."));
        verify(repository).findAll();
    }
}