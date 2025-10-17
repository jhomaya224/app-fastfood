package Modelo;

public class Usuario extends Persona {
   String tipoUsuario;
   String direccion;
   //constructor

    public Usuario(String nombre, String cedula, String correo, String password, String tipoUsuario, String direccion) {
        super(nombre, cedula, correo, password);
        this.tipoUsuario = tipoUsuario;
        this.direccion = direccion;
        
    }
   
    //encapsulamiento
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
   
}
