USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [CATALOGO].[VW_PRODUCTO] Fecha de script: 26/11/2026 9:00:45 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE   VIEW [CATALOGO].[VW_PRODUCTO]
AS
SELECT
    p.cod_producto,
    p.num_serie,
    p.nom_prod,
    p.precio_unidad,
    p.stock_actual,
    p.estado,
    p.cod_inventario,
    pf.genero,
    pf.cont_ml,
    a.tipo_accesorio,
    a.material
FROM CATALOGO.PRODUCTO p
LEFT JOIN CATALOGO.PERFUME pf
    ON pf.cod_producto = p.cod_producto
LEFT JOIN CATALOGO.ACCESORIO a
    ON a.cod_producto = p.cod_producto;

GO


USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [CATALOGO].[VW_STOCK_BAJO] Fecha de script: 26/11/2026 9:01:05 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


-- VISTA 5: Productos con stock bajo
-- Requerimiento: saber que productos tienen 10 unidades o menos y en que inventario estan.
-- Beneficio: el almacenero sabe que debe reponer antes de quedarse sin stock.
CREATE VIEW [CATALOGO].[VW_STOCK_BAJO]
AS
SELECT p.cod_producto, p.num_serie, p.nom_prod, p.stock_actual,
       i.nombre AS inventario
FROM CATALOGO.PRODUCTO p
INNER JOIN INVENTARIO.INVENTARIO i ON i.cod_inventario = p.cod_inventario
WHERE p.stock_actual <= 10;

GO

USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [COMPRAS].[VW_COMPRAS_REGISTRADAS] Fecha de script: 26/11/2026 9:01:35 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE   VIEW [COMPRAS].[VW_COMPRAS_REGISTRADAS]
AS
SELECT c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago,
       pr.nom_empresa,SUM(cp.cantidad * cp.precio_compra) AS total
FROM COMPRAS.COMPRA c
INNER JOIN COMPRAS.PROVEEDOR pr ON pr.cod_proveedor = c.cod_proveedor
INNER JOIN COMPRAS.COMPRA_PRODUCTO cp ON cp.cod_compra = c.cod_compra
GROUP BY c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago, pr.nom_empresa;

GO
USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [COMPRAS].[VW_DETALLE_COMPRA] Fecha de script: 26/11/2026 9:01:47 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE VIEW [COMPRAS].[VW_DETALLE_COMPRA]
AS
SELECT c.cod_compra, c.num_serie, c.fecha_compra, c.estado, c.tipo_pago,
       pr.nom_empresa, pr.ruc,
       p.num_serie AS serie_producto,p.nom_prod,cp.precio_compra,cp.cantidad
FROM COMPRAS.COMPRA c
INNER JOIN COMPRAS.PROVEEDOR pr ON pr.cod_proveedor = c.cod_proveedor
INNER JOIN COMPRAS.COMPRA_PRODUCTO cp ON cp.cod_compra = c.cod_compra
INNER JOIN CATALOGO.PRODUCTO p ON p.cod_producto = cp.cod_producto;

GO
USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [RRHH].[VW_EMPLEADO_SIN_USUARIO] Fecha de script: 26/11/2026 9:02:02 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


CREATE VIEW [RRHH].[VW_EMPLEADO_SIN_USUARIO]
AS
SELECT E.cod_empleado, E.nombre, E.apellido, E.cargo
FROM RRHH.EMPLEADO AS E
LEFT JOIN RRHH.USUARIO AS U ON U.cod_empleado = E.cod_empleado
WHERE U.cod_empleado IS NULL
AND E.estado = 'ACTIVO';
GO

USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [RRHH].[VW_EMPLEADO_SUPERVISOR] Fecha de script: 26/11/2026 9:02:16 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE   VIEW [RRHH].[VW_EMPLEADO_SUPERVISOR]
AS
SELECT e.cod_empleado, e.num_serie, e.dni, e.correo,
       e.nombre, e.apellido, e.telefono, e.direccion,
       e.fecha_nac, e.fecha_ingreso, e.cargo, e.estado,
       s.nombre AS nombre_supervisor,
       s.apellido AS apellido_supervisor
FROM RRHH.EMPLEADO e
LEFT JOIN RRHH.EMPLEADO s ON s.cod_empleado = e.cod_emplesupervisor;

GO

USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [RRHH].[VW_USUARIO] Fecha de script: 26/11/2026 9:02:30 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE   VIEW [RRHH].[VW_USUARIO]
AS
SELECT u.cod_usuario, u.nom_usuario, u.estado,
       e.cod_empleado, e.nombre, e.apellido, e.cargo
FROM RRHH.USUARIO u
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = u.cod_empleado;

GO

USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [VENTAS].[VW_DETALLE_FACTURA] Fecha de script: 26/11/2026 9:02:47 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


-- VISTA 2: Detalle de facturas
-- Requerimiento: consultar cada factura con su cliente, vendedor y productos vendidos.
-- Beneficio: permite reimprimir comprobantes y atender reclamos de clientes.
CREATE VIEW [VENTAS].[VW_DETALLE_FACTURA]
AS
SELECT f.cod_factura, f.num_factura, v.cod_venta, v.fecha_venta, v.tipo_pago,
       c.nombre AS nombre_cliente, c.apellido AS apellido_cliente,
       e.nombre AS nombre_vendedor, e.apellido AS apellido_vendedor,
       p.nom_prod, vp.cantidad, vp.precio_unitario, vp.sub_total
FROM VENTAS.FACTURA f
INNER JOIN VENTAS.VENTA v ON v.cod_venta = f.cod_venta
INNER JOIN VENTAS.CLIENTE c ON c.cod_cliente = v.cod_cliente
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = v.cod_empleado
INNER JOIN VENTAS.VENTA_PRODUCTO vp ON vp.cod_venta = v.cod_venta
INNER JOIN CATALOGO.PRODUCTO p ON p.cod_producto = vp.cod_producto;

GO
USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [VENTAS].[VW_DETALLE_VENTA] Fecha de script: 26/11/2026 9:03:01 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE   VIEW [VENTAS].[VW_DETALLE_VENTA]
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
USE [BD_GJELPERFUMS]
GO

/****** Objeto: View [VENTAS].[VW_VENTAS_REGISTRADAS] Fecha de script: 26/11/2026 9:03:11 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE VIEW [VENTAS].[VW_VENTAS_REGISTRADAS]
AS
SELECT v.cod_venta, v.num_serie, v.fecha_venta,v.cod_empleado, v.estado, v.tipo_pago,e.cargo,
       c.nombre AS nombre_cliente, c.apellido AS apellido_cliente,
       e.nombre AS nombre_vendedor, e.apellido AS apellido_vendedor
FROM VENTAS.VENTA v
INNER JOIN VENTAS.CLIENTE c ON c.cod_cliente = v.cod_cliente
INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = v.cod_empleado

GO

USE [BD_GJELPERFUMS]
GO

/****** Objeto: StoredProcedure [RRHH].[usp_login] Fecha de script: 26/11/2026 9:03:32 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

--PROCEDIMIENTO ALMACENADO PARA VALIDAR  EL CORREO Y LA CONTRASEÑA EN LA APP
CREATE PROCEDURE [RRHH].[usp_login] @usuario VARCHAR(60)
AS BEGIN
    SET NOCOUNT ON;
    SELECT u.cod_usuario, u.nom_usuario,u.contrasena,        
           e.cod_empleado,e.nombre + ' ' + e.apellido AS nombre_completo,
           e.cargo
    FROM RRHH.USUARIO u
    INNER JOIN RRHH.EMPLEADO e ON e.cod_empleado = u.cod_empleado
    WHERE (u.nom_usuario = @usuario OR e.correo =@usuario)
      AND u.estado = 1
      AND e.estado = 'ACTIVO';
END;
GO





