package com.pruebatecnica.microservicio.app.productos.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponse {
	
	 private List<Producto> productos;
	 private int codigoRespuesta;
	 private String mensajeRespuesta;


}
