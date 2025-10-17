/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


import java.util.LinkedList;

/**
 *
 * @author INTERNET
 */
public class GestionarProductos {
        public static LinkedList<Producto> listaProductos = new LinkedList<>();
    
        public void AgregarProducto(Producto producto){
            
            listaProductos.add(producto);
        }
            public LinkedList<Producto> ListarProductos() {
        //listaUsuarios.clear(); 
        return listaProductos;
    }
      public Producto buscarProducto(String codigoal) {
        //foreach
        for (Producto producto: listaProductos) {
            if(producto.getCodigoal().equals(codigoal)) {
                return producto;
            }
        }
        return null;
    }
      public void editarProducto(Producto actualizado) {
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto producto = listaProductos.get(i);
            if (producto.getCodigoal().equals(actualizado.getCodigoal())) {
                listaProductos.set(i, actualizado);
                System.out.println("Usuario actualizado: " + actualizado.getNcomida());
                break;
            }
        }
    }
      
      public void eliminarProducto(String codigoal) {
        /*for (Usuario usuario: listaUsuarios){
           if(usuario.getCedula().equals)*/
        //funcion flecha en una sola linea for e if
        listaProductos.removeIf(producto -> producto.getCodigoal().equals(codigoal));
    }


      
}
