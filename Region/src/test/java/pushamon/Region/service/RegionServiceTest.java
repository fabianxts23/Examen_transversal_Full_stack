package pushamon.Region.service;



import pushamon.Region.DTO.RegionDTO;

import pushamon.Region.model.Region;

import pushamon.Region.repository.RegionRepository;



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

@DisplayName("Pruebas unitarias para RegionService")

public class RegionServiceTest {



    @Mock

    private RegionRepository repository;



    @InjectMocks

    private RegionService service;



    private Region region;



    @BeforeEach

    public void setUp() {

        region = new Region(

                1L,

                "Kanto",

                "Templado",

                1,

                10,

                8

        );

    }



    @Test

    @DisplayName("Debe listar todas las regiones correctamente")

    public void obtenerTodos_deberiaRetornarListaDeRegiones() {

        when(repository.findAll()).thenReturn(List.of(region));



        List<?> resultado = service.obtenerTodos();



        assertNotNull(resultado);

        assertEquals(1, resultado.size());

        verify(repository).findAll();

    }



    @Test

    @DisplayName("Debe buscar una región por ID cuando existe")

    public void obtenerPorId_cuandoExiste_deberiaRetornarRegion() {

        when(repository.findById(1L)).thenReturn(Optional.of(region));



        Region resultado = service.obtenerPorId(1L);



        assertNotNull(resultado);

        assertEquals(1L, resultado.getId());

        assertEquals("Kanto", resultado.getNombre());

        verify(repository).findById(1L);

    }



    @Test

    @DisplayName("Debe lanzar RuntimeException cuando la región no existe")

    public void obtenerPorId_cuandoNoExiste_deberiaLanzarExcepcion() {

        when(repository.findById(99L)).thenReturn(Optional.empty());



        RuntimeException exception = assertThrows(

                RuntimeException.class,

                () -> service.obtenerPorId(99L)

        );



        assertEquals("Region no encontrada con id: 99", exception.getMessage());

        verify(repository).findById(99L);

    }



    @Test

    @DisplayName("Debe guardar una región correctamente")

    public void crear_deberiaGuardarYRetornarRegion() {

        when(repository.save(region)).thenReturn(region);



        Region resultado = service.crear(region);



        assertNotNull(resultado);

        assertEquals("Kanto", resultado.getNombre());

        verify(repository).save(region);

    }



    @Test

    @DisplayName("Debe actualizar los datos de una región existente")

    public void actualizar_deberiaModificarYGuardarRegion() {

        Region regionActualizada = new Region(1L, "Johto", "Lluvioso", 2, 8, 8);



        when(repository.findById(1L)).thenReturn(Optional.of(region));

        when(repository.save(region)).thenReturn(region);



        Region resultado = service.actualizar(1L, regionActualizada);



        assertNotNull(resultado);

        assertEquals("Johto", resultado.getNombre());

        assertEquals(2, resultado.getGeneracion());

        verify(repository).findById(1L);

        verify(repository).save(region);

    }



    @Test

    @DisplayName("Debe eliminar una región por ID buscando su existencia previamente")

    public void eliminar_deberiaEliminarRegionPorId() {

        when(repository.findById(1L)).thenReturn(Optional.of(region));

        doNothing().when(repository).delete(region);



        service.eliminar(1L);



        verify(repository).findById(1L);

        verify(repository).delete(region);

    }



    @Test

    @DisplayName("Debe transformar las regiones a DTO calculando el total de lugares")

    public void obtenerListadoDTO_deberiaRetornarListaDeDTOsConSuma() {

        when(repository.findAll()).thenReturn(List.of(region));



        List<RegionDTO> resultado = service.obtenerListadoDTO();



        assertNotNull(resultado);

        assertEquals(1, resultado.size());

        assertEquals("Kanto", resultado.get(0).getNombre());

        assertEquals(18, resultado.get(0).getTotalLugares()); // 10 ciudades + 8 gimnasios

        verify(repository).findAll();

    }

}