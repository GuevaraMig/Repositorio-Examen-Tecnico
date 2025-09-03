package com.pruebatecnica.microservicio.app.productos;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.pruebatecnica.microservicio.app.productos.entity.Producto;
import com.pruebatecnica.microservicio.app.productos.entity.ProductoResponse;
import com.pruebatecnica.microservicio.app.productos.repository.ProductoRepository;
import com.pruebatecnica.microservicio.app.productos.service.ProductoServiceImpl;

@SpringBootTest
class MicroservicioProductoApplicationTests {

	 @Mock
    private ProductoRepository productoRepository;
	 
    @InjectMocks
    private ProductoServiceImpl productoService;

    @Test
    public void testInsercionExitosa() {
        Producto producto = new Producto("1", "Producto A", "20250903");
        List<Producto> listaProductos=new ArrayList<>();
        listaProductos.add(producto);
        ProductoResponse mockResponse = new ProductoResponse(listaProductos, 0, "Ejecución con éxito");

        Mockito.when(productoRepository.insertAndList(Mockito.any())).thenReturn(mockResponse);

        ProductoResponse response = productoService.registrarYListar(producto);

        Assertions.assertEquals(0, response.getCodigoRespuesta());
        Assertions.assertEquals("Ejecución con éxito", response.getMensajeRespuesta());
        Assertions.assertEquals(1, response.getProductos().size());
    }

    @Test
    public void testInsercionError() {
    	Producto producto = new Producto("1", "Producto A", "20250903");
        ProductoResponse mockResponse = new ProductoResponse(null, 1, "Error SQL");
        Mockito.when(productoRepository.insertAndList(Mockito.any())).thenReturn(mockResponse);
        ProductoResponse response = productoService.registrarYListar(producto);

        Assertions.assertEquals(1, response.getCodigoRespuesta());
        Assertions.assertEquals("Error SQL", response.getMensajeRespuesta());
        Assertions.assertEquals(null, response.getProductos());
    }



}
