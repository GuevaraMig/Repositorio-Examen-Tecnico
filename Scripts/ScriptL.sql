CREATE TABLE productos (
    id_producto VARCHAR2(50),
    nombre VARCHAR2(100),
    fec_registro DATE
);

CREATE INDEX idx_fec_registro ON productos(TO_CHAR(fec_registro, 'YYYYMMDD'))

CREATE OR REPLACE PROCEDURE sp_insertAndListProducts (
    idProducto        IN  VARCHAR2,
    nombre            IN  VARCHAR2,
    fecRegistroStr    IN  VARCHAR2,
    cursor            OUT SYS_REFCURSOR,
    codigoRespuesta   OUT NUMBER,
    mensajeRespuesta  OUT VARCHAR2
)
AS
    v_fecha DATE;
BEGIN

    v_fecha := TO_DATE(fecRegistroStr, 'YYYYMMDD');

    INSERT INTO productos (id_producto, nombre, fec_registro)
    VALUES (idProducto, nombre, v_fecha);

    OPEN cursor FOR
        SELECT id_producto, nombre, TO_CHAR(fec_registro, 'YYYYMMDD') AS fec_registro_str
        FROM productos
        WHERE fec_registro = v_fecha;

    codigoRespuesta := 0;
    mensajeRespuesta := 'Ejecución con éxito';

EXCEPTION
    WHEN OTHERS THEN
        codigoRespuesta := 1;
        mensajeRespuesta := SQLERRM;
END;
/


SELECT * FROM productos;
--LIMPIA DATOS
DELETE FROM productos;



