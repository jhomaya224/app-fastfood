package Modelo;

public class Producto {
    String Ncomida;
    String Descripcion;
    String Categoria;
    double Precio;
    String Codigoal;

    public Producto(String Ncomida, String Descripcion, String Categoria, double Precio, String Codigoal) {
        this.Ncomida = Ncomida;
        this.Descripcion = Descripcion;
        this.Categoria = Categoria;
        this.Precio = Precio;
        this.Codigoal=Codigoal;
    }

    public String getNcomida() {
        return Ncomida;
    }

    public void setNcomida(String Ncomida) {
        this.Ncomida = Ncomida;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public String getCodigoal() {
        return Codigoal;
    }

    public void setCodigoal(String Codigoal) {
        this.Codigoal = Codigoal;
    }
    
    
    
}
