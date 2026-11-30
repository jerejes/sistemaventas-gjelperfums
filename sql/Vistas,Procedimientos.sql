-- Muestra todos los productos con sus datos de perfume (género, contenido en ml) o de accesorio (tipo, material).
CREATE VIEW CATALOGO.VW_PRODUCTO
AS
SELECT p.cod_producto, p.num_serie, p.nom_prod, p.precio_unidad,
       p.stock_actual, p.estado, p.cod_inventario,
       pf.genero, pf.cont_ml,
       a.tipo_accesorio, a.material
FROM CATALOGO.PRODUCTO p
LEFT JOIN CATALOGO.PERFUME pf ON pf.cod_producto = p.cod_producto
LEFT JOIN CATALOGO.ACCESORIO a ON a.cod_producto = p.cod_producto;
GO

--Lista los productos con 10 unidades o menos de stock y el inventario donde están.
-- VISTA 5: Productos con stock bajo
-- Requerimiento: saber que productos tienen 10 unidades o menos y en que inventario estan.
-- Beneficio: el almacenero sabe que debe reponer antes de quedarse sin stock.
CREATE VIEW CATALOGO.VW_STOCK_BAJO
AS
SELECT p.cod_producto, p.num_serie, p.nom_prod, p.stock_actual,
       i.nombre AS inventario
FROM CATALOGO.PRODUCTO p
INNER JOIN INVENTARIO.INVENTARIO i ON i.cod_inventario = p.cod_inventario
WHERE p.stock_actual <= 10;
GO

--Muestra cada compra con su proveedor y el total (cantidad x precio de compra).
CREATE VIEW COMPRAS.VW_COMPRAS_REGISTRADAS
AS
SELECT c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago,
       pr.nom_empresa,SUM(cp.cantidad * cp.precio_compra) AS total
FROM COMPRAS.COMPRA c
INNER JOIN COMPRAS.PROVEEDOR pr ON pr.cod_proveedor = c.cod_proveedor
INNER JOIN COMPRAS.COMPRA_PRODUCTO cp ON cp.cod_compra = c.cod_compra
GROUP BY c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago, pr.nom_empresa;
GO

--Muestra el detalle de cada compra: proveedor (con RUC) y los productos comprados con su cantidad y precio.
CREATE VIEW COMPRAS.VW_DETALLE_COMPRA
AS
SELECT c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago,
       pr.nom_empresa, pr.ruc,
       p.num_serie AS serie_producto,p.nom_prod,cp.precio_compra,cp.cantidad
FROM COMPRAS.COMPRA c
INNER JOIN COMPRAS.PROVEEDOR pr ON pr.cod_proveedor = c.cod_proveedor
INNER JOIN COMPRAS.COMPRA_PRODUCTO cp ON cp.cod_compra = c.cod_compra
INNER JOIN CATALOGO.PRODUCTO p ON p.cod_producto = cp.cod_producto;
GO

-- Lista los empleados activos que todavía no tienen un usuario asignado en el sistema.
CREATE VIEW RRHH.VW_EMPLEADO_SIN_USUARIO
AS
SELECT E.cod_empleado, E.nombre, E.apellido, E.cargo
FROM RRHH.EMPLEADO AS E
LEFT JOIN RRHH.USUARIO AS U ON U.cod_empleado = E.cod_empleado
WHERE U.cod_empleado IS NULL
AND E.estado = 'ACTIVO';
GO

--  Muestra los datos de cada empleado junto con el nombre de su supervisor.
CREATE VIEW RRHH.VW_EMPLEADO_SUPERVISOR
AS
SELECT e.cod_empleado, e.num_serie, e.dni, e.correo,
       e.nombre, e.apellido, e.telefono, e.direccion,
       e.fecha_nac, e.fecha_ingreso, e.cargo, e.estado,
       s.nombre AS nombre_supervisor,
       s.apellido AS apellido_supervisor
FROM RRHH.EMPLEADO e
LEFT JOIN RRHH.EMPLEADO s ON s.cod_empleado = e.cod_emplesupervisor;
GO

--  Muestra los usuarios del sistema con los datos del empleado al que pertenecen.
CREATE VIEW RRHH.VW_USUARIO
AS
SELECT u.cod_usuario, u.nom_usuario, u.estado,
       e.cod_empleado, e.nombre, e.apellido, e.cargo
FROM RRHH.USUARIO u
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = u.cod_empleado;
GO


--Muestra el detalle de cada venta: cliente, vendedor y los productos vendidos con su cantidad y precio.
CREATE   VIEW VENTAS.VW_DETALLE_VENTA
AS
SELECT v.cod_venta, v.num_serie, v.fecha_venta, v.estado, v.tipo_pago,
       c.nombre AS nombre_cliente, c.apellido AS apellido_cliente, c.dni AS dni_cliente,
       e.nombre AS nombre_vendedor, e.apellido AS apellido_vendedor,
       p.cod_producto, p.num_serie AS serie_producto, p.nom_prod,
       vp.cantidad, vp.precio_unitario
FROM VENTAS.VENTA v
INNER JOIN VENTAS.CLIENTE c ON c.cod_cliente = v.cod_cliente
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = v.cod_empleado
INNER JOIN VENTAS.VENTA_PRODUCTO vp ON vp.cod_venta = v.cod_venta
INNER JOIN CATALOGO.PRODUCTO p ON p.cod_producto = vp.cod_producto;
GO

--Lista las ventas registradas con su cliente y el vendedor que las realizó.
CREATE VIEW VENTAS.VW_VENTAS_REGISTRADAS
AS
SELECT v.cod_venta, v.num_serie, v.fecha_venta,v.cod_empleado, v.estado, v.tipo_pago,e.cargo,
       c.nombre AS nombre_cliente, c.apellido AS apellido_cliente,
       e.nombre AS nombre_vendedor, e.apellido AS apellido_vendedor
FROM VENTAS.VENTA v
INNER JOIN VENTAS.CLIENTE c ON c.cod_cliente = v.cod_cliente
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = v.cod_empleado
GO

--  Valida el acceso a la app: busca por usuario o correo a un usuario activo con empleado activo y devuelve sus datos.
--PROCEDIMIENTO ALMACENADO PARA VALIDAR  EL CORREO Y LA CONTRASEÑA EN LA APP
CREATE PROCEDURE  RRHH.usp_login @usuario VARCHAR(60)
AS BEGIN
    SET NOCOUNT ON;
    SELECT u.cod_usuario, u.nom_usuario,u.contrasena,        
           e.cod_empleado,e.nombre + ' ' + e.apellido AS nombre_completo,
           e.cargo,e.num_serie
    FROM RRHH.USUARIO u
    INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = u.cod_empleado
    WHERE (u.nom_usuario = @usuario OR e.correo =@usuario)
      AND u.estado = 1
      AND e.estado = 'ACTIVO';
END;
GO
