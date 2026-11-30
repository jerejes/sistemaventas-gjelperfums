Proyecto_PerfumesG5 – GJELPERFUMS
Sistema de escritorio para la gestión de una perfumería:
inicio de sesión con roles, catálogo, compras, ventas y reportes.
Desarrollado en Java (Swing) con base de datos SQL Server.

Versión actual: v1.1

Integrantes (Grupo 5)
AGUILAR RODRIGUEZ JEREMY JESUS
CHUICA TELLO DAYSON FABIAN 
LESKOVICA PINEDA GJEMAIL
QUISPE LAINES JOAQUIN AARON

Tecnologías
Java 25 (LTS)
NetBeans (proyecto Ant, sin Maven)
Java Swing con FlatLaf (FlatMacDarkLaf)
SQL Server (base de datos BD_GJELPERFUMS)
Driver JDBC mssql-jdbc
OpenPDF (generación de PDF)
jBCrypt (cifrado de contraseñas)

Librerías incluidas (carpeta lib/)
FlatLaf	3.7.2	Apariencia moderna de la interfaz Swing
JGoodies Looks / Common	2.4.1 / 1.2.0	Apariencia y utilidades de interfaz
JCalendar	1.4	Selector de fechas
mssql-jdbc	13.6.0 (jre11)	Conexión a SQL Server
OpenPDF	3.0.6	Generación de documentos PDF
jBCrypt	0.4	Cifrado (hash) de contraseñas

Requisitos previos
JDK 25 instalado.
NetBeans con soporte para Java.
SQL Server y SQL Server Management Studio (SSMS).
Autenticación SQL habilitada en el servidor, con el puerto TCP 1433 activo.
Librerías en la carpeta lib/ (o agregadas al proyecto): FlatLaf, mssql-jdbc

Instalación y ejecución
SI ESTAS EN GITHUB

1. Clonar el repositorio
git clone https://github.com/jerejes/sistemaventas-gjelperfums.git

Si tienes el archivo ZIP
Descomprime el .zip en una carpeta de tu computadora (por ejemplo, C:\Proyectos\).
Entra a la carpeta descomprimida y verifica que contenga src/, sql/, lib/ y README.md.
Continúa con el paso 2 (crear la base de datos). No necesitas Git.

2. Crear la base de datos

Abre SSMS y ejecuta, en este orden, los scripts de la carpeta sql/:

Orden	Script	Contenido
1	base de datos.sql	Crea BD_GJELPERFUMS, esquemas y tablas
2	view ,procedure.sql	Procedimientos almacenados (RRHH.usp_login, etc.) y vistas

3. Configurar la conexión
Edita la clase de conexión (paquete conexionSqlServer) con tus datos:
java
String url = "jdbc:sqlserver://localhost:1433;databaseName=BD_GJELPERFUMS;encrypt=true;trustServerCertificate=true";
String usuario = "user_app";
String clave = "<CLAVE-DEL-USUARIO-DE-LA-APP>";

4. Abrir y ejecutar el proyecto
En NetBeans: File → Open Project y selecciona la carpeta del proyecto.
Clic derecho en el proyecto → Properties → Libraries y verifica que los jars estén agregados.
Ejecuta con Run Project (F6). La clase principal abre la pantalla de Login.

Estructura del proyecto
Proyecto_PerfumesG5/
├── src/
│   ├── conexionSqlServer/  Conexión a la base de datos SQL Server
│   ├── dao/                Acceso a datos (UsuarioDAO, ...)
│   ├── imagenes/           Recursos gráficos (logo, fondos, íconos)
│   ├── modelo/             Clases de dominio (Usuario, Empleado, ...)
│   ├── principal/          Clase principal que inicia la aplicación
│   ├── render/             Renderizadores personalizados de componentes Swing
│   ├── reportes/           Generación de reportes y documentos PDF
│   └── Vista/              Formularios Swing 
├── sql/            Scripts de SQL Server
├── lib/            Librerías externas
└── README.md

Usuarios de prueba

El acceso se puede hacer con nombre de usuario o correo del empleado.

Primer usuario (administrador)

El primer usuario del sistema se crea directamente desde la base de datos,
al ejecutar los scripts de la carpeta sql/. Es el administrador, y con él se ingresa por primera vez a la aplicación:

Rol	Usuario	Clave
ADMINISTRADOR: ADMINGJELPERFUMS	
CONTRASEÑA: Jeremuy1234!

Versiones
Las versiones entregables están como tags y releases del repositorio:
Tag	Descripción
V1.1 Incluye scripts SQL y aplicacion 
v1.0	Primera versión entregable
