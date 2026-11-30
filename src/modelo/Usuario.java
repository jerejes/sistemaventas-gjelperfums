package modelo;
public class Usuario 
{  private int codUsuario; 
    private String nomUsuario;
    private String contrasena;
    private String estado;
    private Empleado empleado;
   
    public Usuario() {}
    
    public Usuario(int codUsuario, String nomUsuario, String contrasena, 
            String estado,Empleado empleado) {
        this.codUsuario = codUsuario;
        this.nomUsuario = nomUsuario;
        this.contrasena = contrasena;
        this.empleado = empleado;
        this.estado =estado;
    }
    
    public Usuario(String nomUsuario, String contrasena, Empleado empleado,
            String estado) {
        this.nomUsuario = nomUsuario;
        this.contrasena = contrasena;
        this.empleado = empleado;
        this.estado = estado;
    }

    public String getEstado() {
        return estado;}

    public void setEstado(String estado) {
        this.estado = estado;}
    
    public int getCodUsuario() {
        return codUsuario;
    }
    public void setCodUsuario(int codUsuario) {
        this.codUsuario = codUsuario;
    }
    public String getNomUsuario() {
        return nomUsuario;
    }
    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }
    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    public Empleado getEmpleado() {
        return empleado;
    }
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}
