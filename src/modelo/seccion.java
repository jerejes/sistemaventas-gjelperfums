package modelo;
public class seccion 
{
    private static Usuario usuarioActual;
    public static void iniciar(Usuario u) {
        usuarioActual = u;
    }

    public static Usuario getUsuario() {
        return usuarioActual;
    }

    public static void cerrar() {
        usuarioActual = null;
    }
}
