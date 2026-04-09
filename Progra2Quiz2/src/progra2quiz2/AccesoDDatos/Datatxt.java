/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progra2quiz2.AccesoDDatos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import progra2quiz2.Entidades.Producto;

/**
 *
 * @author qianp
 */
public class Datatxt {

    public static boolean exists(int id) throws IOException {
           List<Producto> productos = new Datatxt().LeerProducto("Info.txt"); // Use your actual file path
    for (Producto p : productos) {
        if (p.getId() == id) {
            return true;
        }
    }
    return false;
    //Codigo creodo por IA
    }
    
   public void RevisionTxT(String InfoTxT) throws IOException{
            File file = new File("Info.txt");   
            if (!file.exists()){
                file.createNewFile();
            }
        //Crea el txt si no hay uno ya hecho
       }
   
 
   public void ProductoTxT(String filePath, Producto producto, boolean append) throws IOException {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
        String line = producto.getId() + "," 
                    + producto.getNombre() + "," 
                    + producto.getCantidad() + "," 
                    + producto.getPrecio() + "," 
                    + producto.getPrecioTotal();
        writer.write(line);
        writer.newLine();
        //Escribe los datos de cada product en el txt
    }
}
   
   
public List<Producto> LeerProducto(String filePath) throws IOException { 
    List<Producto> productos = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String nombre = parts[1];
                int cantidad = Integer.parseInt(parts[2]);
                float precio = Float.parseFloat(parts[3]);
                float precioTotal = Float.parseFloat(parts[4]);
                Producto producto = new Producto(id, nombre, cantidad, precio, precioTotal);
                productos.add(producto);
        //Codigo Por IA, Lee lo que esta en el txt y los agruega a un array segun su orden 
            }
        }
    }
    return productos;
}

public void ActualizaProductos(String filePath, Producto updatedProducto) throws IOException {
    List<Producto> productos = LeerProducto(filePath);
    for (int i = 0; i < productos.size(); i++) {
        if (productos.get(i).getId() == updatedProducto.getId()) {
            productos.set(i, updatedProducto);
            break;
        }
    }
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
        for (Producto p : productos) {
            String line = p.getId() + "," 
                        + p.getNombre() + "," 
                        + p.getCantidad() + "," 
                        + p.getPrecio() + "," 
                        + p.getPrecioTotal();
            writer.write(line);
            writer.newLine();
        }
    }
    //Codigo por IA, Actualiza los productos si el usuario desea cambiar el precio
}
public void BorrarProducto(String filePath, int productoId) throws IOException {
    List<Producto> productos = LeerProducto(filePath);
    productos.removeIf(p -> p.getId() == productoId);
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
        for (Producto p : productos) {
            String line = p.getId() + "," 
                        + p.getNombre() + "," 
                        + p.getCantidad() + "," 
                        + p.getPrecio() + "," 
                        + p.getPrecioTotal();
            writer.write(line);
            writer.newLine();
        }
    }
    //Codigo Por IA, Borra un producto por si queda sin cantidad o si el usuario desea 
}

}
