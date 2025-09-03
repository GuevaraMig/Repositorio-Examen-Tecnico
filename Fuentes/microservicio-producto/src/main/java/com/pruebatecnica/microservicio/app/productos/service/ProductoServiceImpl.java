package com.pruebatecnica.microservicio.app.productos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.microservicio.app.productos.entity.Producto;
import com.pruebatecnica.microservicio.app.productos.entity.ProductoResponse;
import com.pruebatecnica.microservicio.app.productos.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

	@Autowired
	private ProductoRepository repository;
	@Override
	public ProductoResponse registrarYListar(Producto producto) {

		return repository.insertAndList(producto);
	}

}
