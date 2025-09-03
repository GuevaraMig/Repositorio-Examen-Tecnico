package com.pruebatecnica.microservicio.app.productos.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;

import org.springframework.stereotype.Repository;

import com.pruebatecnica.microservicio.app.productos.entity.Producto;
import com.pruebatecnica.microservicio.app.productos.entity.ProductoResponse;

@Repository
public class ProductoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public ProductoResponse insertAndList(Producto producto) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_insertAndListProducts");

        // Parámetros de entrada
        query.registerStoredProcedureParameter("idProducto", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("nombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("fecRegistroStr", String.class, ParameterMode.IN);

        // Parámetros de salida
        query.registerStoredProcedureParameter("cursor", void.class, ParameterMode.REF_CURSOR);
        query.registerStoredProcedureParameter("codigoRespuesta", Integer.class, ParameterMode.OUT);
        query.registerStoredProcedureParameter("mensajeRespuesta", String.class, ParameterMode.OUT);

        // Asignación de valores de entrada
        query.setParameter("idProducto", producto.getIdProducto());
        query.setParameter("nombre", producto.getNombre());
        query.setParameter("fecRegistroStr", producto.getFecRegistro());
        

        query.execute();

        // Recuperar el cursor como ResultSet
        ResultSet rs = (ResultSet) query.getOutputParameterValue("cursor");

        List<Producto> productos = new ArrayList<>();

        try {
            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getString("id_producto")); 
                p.setNombre(rs.getString("nombre"));
                p.setFecRegistro(rs.getString("fec_registro_str"));

                productos.add(p);
            }
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error al leer el cursor del procedimiento almacenado", e);
        }

        int codigoRespuesta = (Integer) query.getOutputParameterValue("codigoRespuesta");
        String mensajeRespuesta = (String) query.getOutputParameterValue("mensajeRespuesta");

        return new ProductoResponse(productos, codigoRespuesta, mensajeRespuesta);
        
 
    }
}


