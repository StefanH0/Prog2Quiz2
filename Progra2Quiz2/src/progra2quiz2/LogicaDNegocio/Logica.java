/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progra2quiz2.LogicaDNegocio;

import java.io.IOException;
import java.util.List;
import progra2quiz2.AccesoDDatos.Datatxt;
import progra2quiz2.Entidades.Producto;

/**
 *
 * @author qianp
 */
public class Logica {
    
    private Datatxt datatxt;
    
        public Logica() {
        this.datatxt = new Datatxt();
        }
    
    
    public void AñadirProducto(Producto producto)throws IOException {
        if(producto.getCantidad() < 0 || producto.getPrecio() < 0){
            throw new IllegalArgumentException("Cantidad y Precio no pueden ser negativo");
        //por si añade un valor invalido
        }        
        producto.setPrecioTotal(producto.getCantidad() * producto.getPrecio());
        //Multiplica el precio del producto por la cantidad de productos que hay
        
        if (Datatxt.exists(producto.getId())) {
            throw new IllegalArgumentException("Esta producto ya tiene un id"); 
        //Verifica si ya existe un producto con tiene un id dedicado
    }   
        datatxt.ProductoTxT("Info.txt", producto, true);
        //Codigo de IA 
        
    }
        public List<Producto> listarProductos() throws IOException {
        return datatxt.LeerProducto("Info.txt");
    }
    
        public Producto buscarProductoPorId(int id) throws IOException {
        List<Producto> productos = datatxt.LeerProducto("Info.txt");
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
        public void actualizarProducto(Producto productoActualizado) throws IOException {
        if(productoActualizado.getCantidad() < 0 || productoActualizado.getPrecio() < 0){
            throw new IllegalArgumentException("Cantidad y Precio no pueden ser negativo");
        }
        productoActualizado.setPrecioTotal(productoActualizado.getCantidad() * productoActualizado.getPrecio());
        datatxt.ActualizaProductos("Info.txt", productoActualizado);
    }

    public void eliminarProducto(int id) throws IOException {
        datatxt.BorrarProducto("Info.txt", id);
    }
}

    

