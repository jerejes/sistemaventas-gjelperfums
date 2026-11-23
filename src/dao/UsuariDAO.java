package dao;
import java.sql.*;
import conexionSqlServer.conexion;
import modelo.Empleado;
import modelo.Usuario;
import org.mindrot.jbcrypt.BCrypt;
public class UsuariDAO
{
   private static final String usp_login=
                   "EXEC RRHH.usp_login @nom_usuario = ?";
   
   public Usuario validarusuario(String nomUsuario, String contrasenaIngresada)
           throws SQLException
   {
    try (Connection cn = conexion.getConnection();
         CallableStatement cs = cn.prepareCall(usp_login)) 
    {
        cs.setString(1,nomUsuario);
        
        try(ResultSet rs =cs.executeQuery())
        {
            if(rs.next())
            {
               String Hashbd = rs.getString("contrasena");
               if(BCrypt.checkpw(contrasenaIngresada,Hashbd))
               {
                    Empleado emp = new Empleado();
                    emp.setCodPersona(rs.getInt("cod_empleado"));
                    emp.setNombre(rs.getString("nombre_completo"));
                    emp.setCargo(rs.getString("cargo"));

                    Usuario us = new Usuario();
                    us.setCodUsuario(rs.getInt("cod_usuario"));
                    us.setNomUsuario(rs.getString("nom_usuario"));
                    us.setEmpleado(emp);
                    return us;
                  
               }
            }
        }
    return null;
   }
  }
}
