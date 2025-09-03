package com.pruebatecnica.microservicio.app.productos.service;

import com.pruebatecnica.microservicio.app.productos.entity.Producto;
import com.pruebatecnica.microservicio.app.productos.entity.ProductoResponse;

public interface ProductoService {

	ProductoResponse registrarYListar(Producto producto);
	
	
}
