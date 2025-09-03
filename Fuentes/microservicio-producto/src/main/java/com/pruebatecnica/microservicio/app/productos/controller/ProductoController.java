package com.pruebatecnica.microservicio.app.productos.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruebatecnica.microservicio.app.productos.entity.Producto;
import com.pruebatecnica.microservicio.app.productos.entity.ProductoResponse;
import com.pruebatecnica.microservicio.app.productos.service.ProductoService;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @PostMapping
    public ResponseEntity<?> registrarProducto(@Valid @RequestBody Producto producto, BindingResult result) {

    	 if (result.hasErrors()) {
             return validar(result);
         }
    	 
        ProductoResponse response = productoService.registrarYListar(producto);
        return ResponseEntity.ok(response);
        
    }
    
    private ResponseEntity<Map<String, String>> validar(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(err -> {
            errores.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errores);
    }
}