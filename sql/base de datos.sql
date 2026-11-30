CREATE DATABASE BD_GJELPERFUMS
GO

USE BD_GJELPERFUMS
GO

CREATE SCHEMA CATALOGO;
GO
CREATE SCHEMA VENTAS;
GO
CREATE SCHEMA COMPRAS;
GO
CREATE SCHEMA INVENTARIO;
GO
CREATE SCHEMA RRHH;
GO

CREATE TABLE RRHH.EMPLEADO 
(
cod_empleado INT NOT NULL IDENTITY,
--UNIKE
num_serie VARCHAR(45) NOT NULL ,
correo VARCHAR(50) NOT NULL UNIQUE ,
fecha_ingreso DATE NOT NULL ,
dni VARCHAR(8) NOT NULL UNIQUE 
CHECK (LEN(dni) = 8 AND dni NOT LIKE '%[^0-9]%') ,
nombre VARCHAR(35) NOT NULL ,
apellido VARCHAR (35) NOT NULL,
direccion VARCHAR (45) NOT NULL ,
--UNIKE
telefono VARCHAR(9) NOT NULL UNIQUE
CHECK (LEN(telefono) = 9 AND telefono NOT LIKE '%[^0-9]%') ,
fecha_nac DATE NOT NULL ,
cargo VARCHAR (45) NOT NULL 
CHECK (cargo IN ('ADMINISTRADOR','SUPERVISOR','VENDEDOR','ALMACENERO')),
estado VARCHAR(30) NOT NULL CHECK (estado IN('ACTIVO','INACTIVO')),
cod_emplesupervisor INT NULL,
CONSTRAINT PK_EMPLEADO PRIMARY KEY (cod_empleado),
CONSTRAINT FKcod_supervisor FOREIGN KEY (cod_emplesupervisor)
REFERENCES RRHH.EMPLEADO(cod_empleado),
CONSTRAINT CK_EMPLEADO_SUP CHECK(cod_empleado != cod_emplesupervisor),
CONSTRAINT CK_EMPLEADO_REGLA_SUP CHECK ((cargo IN ('VENDEDOR','ALMACENERO')
AND cod_emplesupervisor IS NOT NULL)OR (cargo IN ('SUPERVISOR','ADMINISTRADOR') 
AND cod_emplesupervisor IS NULL))
);
GO

CREATE TABLE RRHH.USUARIO
(
cod_usuario  INT NOT NULL IDENTITY,
nom_usuario  VARCHAR(45) NOT NULL UNIQUE,
contrasena   VARCHAR(255) NOT NULL,
estado       BIT NOT NULL DEFAULT 1,        
cod_empleado INT NOT NULL UNIQUE,
CONSTRAINT PK_USUARIO PRIMARY KEY (cod_usuario),
CONSTRAINT FK_USUARIO_EMPLEADO FOREIGN KEY (cod_empleado)
REFERENCES RRHH.EMPLEADO(cod_empleado)
);
GO

CREATE TABLE VENTAS.CLIENTE
(
cod_cliente INT NOT NULL IDENTITY,
num_serie VARCHAR(45) NOT NULL ,
correo VARCHAR(45) NOT NULL UNIQUE ,
dni VARCHAR(9) NOT NULL UNIQUE 
CHECK (LEN(dni) IN (8) AND dni NOT LIKE '%[^0-9]%') ,
nombre VARCHAR(35) NOT NULL ,
apellido VARCHAR (45) NOT NULL,
direccion VARCHAR (45) NOT NULL ,
telefono VARCHAR(9) NOT NULL UNIQUE
CHECK (LEN(telefono) = 9 AND telefono NOT LIKE '%[^0-9]%') ,
fecha_nac DATE NOT NULL ,
estado VARCHAR(20) NOT NULL CHECK (estado IN('ACTIVO','INACTIVO')),
CONSTRAINT PKcod_cliente PRIMARY KEY (cod_cliente)
);
GO

CREATE TABLE VENTAS.VENTA
(
cod_venta INT NOT NULL IDENTITY ,
num_serie VARCHAR(45) NOT NULL ,
fecha_venta DATE NOT NULL ,
estado VARCHAR(10) NOT NULL CHECK(estado IN('COMPLETADO','ANULADO')),
tipo_pago VARCHAR (35) NOT NULL CHECK(tipo_pago IN('EFECTIVO','TRANSFERENCIA')),
cod_cliente INT NOT NULL ,
cod_empleado INT NOT NULL ,
CONSTRAINT PKcod_venta PRIMARY KEY (cod_venta),
CONSTRAINT FKcod_cliente FOREIGN KEY (cod_cliente)
REFERENCES VENTAS.CLIENTE(cod_cliente),
CONSTRAINT FKcod_empleado_venta FOREIGN KEY (cod_empleado)
REFERENCES RRHH.EMPLEADO(cod_empleado)
);
GO

CREATE TABLE INVENTARIO.INVENTARIO
(
cod_inventario INT NOT NULL IDENTITY ,
nombre VARCHAR(50) NOT NULL ,
CONSTRAINT PKcod_inventario PRIMARY KEY (cod_inventario)
);
GO

--INSERTAR OBLIGATORIO
INSERT INTO INVENTARIO.INVENTARIO
VALUES ('INVENTARIO GJELPERFUMS')

CREATE TABLE CATALOGO.PRODUCTO
(
cod_producto INT NOT NULL IDENTITY,
nom_prod VARCHAR(60) NOT NULL ,
precio_unidad MONEY NOT NULL CHECK(precio_unidad>0),
stock_actual INT NOT NULL CHECK(stock_actual>=0),
estado VARCHAR(30) NOT NULL CHECK (estado IN('ACTIVO','INACTIVO')),
num_serie VARCHAR(35) NOT NULL ,
cod_inventario INT NOT NULL ,
CONSTRAINT PKcod_producto PRIMARY KEY (cod_producto),
CONSTRAINT FKcod_inventario FOREIGN KEY (cod_inventario)
REFERENCES INVENTARIO.INVENTARIO(cod_inventario)
);
GO

CREATE TABLE CATALOGO.PERFUME
(
genero VARCHAR(15) NOT NULL CHECK(genero IN ('Masculino','Femenino')),
cont_ml INT NOT NULL CHECK(cont_ml>0),
cod_producto INT NOT NULL ,
CONSTRAINT PKperfume PRIMARY KEY (cod_producto),
CONSTRAINT FKperfume FOREIGN KEY (cod_producto)
REFERENCES CATALOGO.PRODUCTO(cod_producto)
);
GO

CREATE TABLE CATALOGO.ACCESORIO
(
tipo_accesorio VARCHAR(45) NOT NULL ,
material VARCHAR(45) NOT NULL ,
cod_producto INT NOT NULL ,
CONSTRAINT PKaccesorio PRIMARY KEY (cod_producto),
CONSTRAINT FKaccesorio FOREIGN KEY (cod_producto)
REFERENCES CATALOGO.PRODUCTO(cod_producto)
);
GO

CREATE TABLE VENTAS.VENTA_PRODUCTO
(
cod_producto INT NOT NULL ,
cod_venta INT NOT NULL ,
cantidad INT NOT NULL CHECK(cantidad>0),
precio_unitario MONEY NOT NULL CHECK(precio_unitario>0),
sub_total MONEY NOT NULL CHECK(sub_total>0),
CONSTRAINT PKventa_producto PRIMARY KEY (cod_producto,cod_venta),
CONSTRAINT FKventa_prod_producto FOREIGN KEY (cod_producto)
REFERENCES CATALOGO.PRODUCTO(cod_producto),
CONSTRAINT FKventa_prod_venta FOREIGN KEY (cod_venta)
REFERENCES VENTAS.VENTA(cod_venta)
);
GO

CREATE TABLE COMPRAS.PROVEEDOR
(
cod_proveedor INT NOT NULL IDENTITY ,
num_serie VARCHAR(35) NOT NULL ,
ruc VARCHAR(11) NOT NULL UNIQUE 
CHECK (LEN(ruc) = 11 AND ruc NOT LIKE '%[^0-9]%') ,
--unike nom_empresa
nom_empresa VARCHAR(45) NOT NULL UNIQUE ,
--telefono unike
telefono VARCHAR(9) NOT NULL UNIQUE
CHECK (LEN(telefono) = 9 AND telefono NOT LIKE '%[^0-9]%') ,
calle VARCHAR(45) NOT NULL ,
avenida VARCHAR(45) NOT NULL ,
distrito VARCHAR(45) NOT NULL ,
estado VARCHAR(20) NOT NULL CHECK (estado IN('ACTIVO','INACTIVO')),
CONSTRAINT PKcod_proveedor PRIMARY KEY (cod_proveedor)
);
GO

CREATE TABLE COMPRAS.COMPRA
(
cod_compra INT NOT NULL IDENTITY ,
tipo_pago VARCHAR(45) NOT NULL
CHECK(tipo_pago IN('EFECTIVO','TRANSFERENCIA')),
fecha_compra DATE NOT NULL,
estado VARCHAR(30) NOT NULL,
num_serie VARCHAR(35) NOT NULL ,
cod_proveedor INT NOT NULL ,
CONSTRAINT PKcod_compra PRIMARY KEY (cod_compra),
CONSTRAINT FKcod_proveedor FOREIGN KEY (cod_proveedor)
REFERENCES COMPRAS.PROVEEDOR(cod_proveedor),
CONSTRAINT CK_COMPRA_ESTADO CHECK (estado IN ('COMPLETADO','ANULADO'))
);
GO

CREATE TABLE COMPRAS.COMPRA_PRODUCTO
(
cod_compra INT NOT NULL ,
cod_producto INT NOT NULL ,
cantidad INT NOT NULL CHECK(cantidad>0),
precio_compra MONEY NOT NULL CHECK(precio_compra>0),
CONSTRAINT PKcompra_producto PRIMARY KEY (cod_compra,cod_producto),
CONSTRAINT FKcompra_prod_compra FOREIGN KEY (cod_compra)
REFERENCES COMPRAS.COMPRA(cod_compra),
CONSTRAINT FKcompra_prod_producto FOREIGN KEY (cod_producto)
REFERENCES CATALOGO.PRODUCTO (cod_producto)
);
GO


--OBLIGATORIO , ADMINISTRADOR CON SU CUENTA PARA PODER ENTRAR AL SISTEMA
INSERT INTO RRHH.EMPLEADO (num_serie, correo, fecha_ingreso, dni, nombre, apellido, direccion,
 telefono, fecha_nac, cargo, estado, cod_emplesupervisor)
VALUES('ADMINPR', 'aguilarrodriguez@gmail.com', '2024-01-01', '74631218', 'Jesus', 'aguilar Rodriguez',
 'Av.canta callao', '927632404','2006-05-16', 'ADMINISTRADOR', 'ACTIVO', NULL);
GO
INSERT INTO RRHH.USUARIO (nom_usuario, contrasena, estado, cod_empleado)
VALUES ('ADMINGJELPERFUMS', '$2a$10$jrwtx.kvLx.aWwSK5dQfmOnhDI6CexvY6y5ub9b5/5RCbdGy.lSj6', 1, 1);
GO


