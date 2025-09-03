package com.pruebatecnica.microservicio.app.productos.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
	
	@NotBlank(message = "El idProducto es obligatorio")
    @Size(max = 50, message = "El idProducto no debe superar 50 caracteres")
	private String idProducto;
	@NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no debe superar 100 caracteres")
	private String nombre;
	@NotBlank(message = "La fecha de registro es obligatoria")
    @Pattern(regexp = "\\d{8}", message = "La fecha debe tener formato YYYYMMDD")
	private String fecRegistro;

}
