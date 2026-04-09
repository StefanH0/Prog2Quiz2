/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progra2quiz2.Presentacion;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import progra2quiz2.AccesoDDatos.Datatxt;
import progra2quiz2.Entidades.Producto;
import progra2quiz2.LogicaDNegocio.Logica;



public class MenuMain {
    private static final String FILE_PATH = "Info.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Datatxt data = new Datatxt();

        try {
            data.RevisionTxT(FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error initializing file: " + e.getMessage());
            sc.close();
            return;
        }

        int option = -1;
        while (option != 0) {
            System.out.println("\nMenu:");
            System.out.println("1 - Listar Productos");
            System.out.println("2 - Añadir Producto");
            System.out.println("3 - Actualizar Producto");
            System.out.println("4 - Borrar un Producto");
            System.out.println("0 - Salir");
            System.out.print("Selecione una opcion: ");

            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalido, Ingrese un Numero");
                continue;
            }

            try {
                switch (option) {
                    case 1:
                        List<Producto> productos = data.LeerProducto(FILE_PATH);
                        if (productos.isEmpty()) {
                            System.out.println("No hay productos encontrados");
                        } else {
                            for (Producto p : productos) {
                                System.out.printf("ID=%d, Nombre=%s, Cantidad=%d, Precio=%.2f, Total=%.2f%n",
                                        p.getId(), p.getNombre(), p.getCantidad(), p.getPrecio(), p.getPrecioTotal());
                            }
                        }
                        break;

                    case 2:
                        Producto nuevo = leerProducto(sc, true);
                        nuevo.setPrecioTotal(nuevo.getCantidad() * nuevo.getPrecio());
                        if (exists(data, nuevo.getId())) {
                            System.out.println("Este producto ya existe.");
                        } else {
                            data.ProductoTxT(FILE_PATH, nuevo, true);
                            System.out.println("Producto añadido.");
                        }
                        break;

                    case 3:
                        System.out.print("Entre un ID para actualizar: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        Producto toUpdate = findById(data, updateId);
                        if (toUpdate == null) {
                            System.out.println("Producto no Encontrado.");
                        } else {
                            System.out.println("Producto Corriente: " + formatProducto(toUpdate));
                            Producto updated = leerProducto(sc, false);
                            updated.setId(updateId);
                            updated.setPrecioTotal(updated.getCantidad() * updated.getPrecio());
                            data.ActualizaProductos(FILE_PATH, updated);
                            System.out.println("Producto Actualizado.");
                        }
                        break;

                    case 4:
                        System.out.print("Entre un el ID del producto que desea borrar: ");
                        int deleteId = Integer.parseInt(sc.nextLine());
                        data.BorrarProducto(FILE_PATH, deleteId);
                        System.out.println("Producto Borrado.");
                        break;

                    case 0:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion Invalida.");
                }
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Formato Invalido");
            }
        }

        sc.close();
        //Hace un selecionar por mediante numeros para continuar
    }

    private static Producto leerProducto(Scanner sc, boolean pedirId) {
        int id = 0;
        if (pedirId) {
            System.out.print("Ingrese ID: ");
            id = Integer.parseInt(sc.nextLine());
        }
        System.out.print("Ingrese Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese Cantidad: ");
        int cantidad = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese Precio: ");
        float precio = Float.parseFloat(sc.nextLine());

        return new Producto(id, nombre, cantidad, precio, cantidad * precio);
        //Aqui el usuario crea el producto
    }

    private static boolean exists(Datatxt data, int id) throws IOException {
        List<Producto> productos = data.LeerProducto(FILE_PATH);
        for (Producto p : productos) {
            if (p.getId() == id) {
                return true;

            }
        }
        return false;
    }

    private static Producto findById(Datatxt data, int id) throws IOException {
        List<Producto> productos = data.LeerProducto(FILE_PATH);
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
                //Buscador medianteID
            }
        }
        return null;
    }

    private static String formatProducto(Producto p) {
        return String.format("ID=%d, Nombre=%s, Cantidad=%d, Precio=%.2f, Total=%.2f",
                p.getId(), p.getNombre(), p.getCantidad(), p.getPrecio(), p.getPrecioTotal());
    }
    //Formato General
    }
    //Main generado por IA usando el resto del codigo como base    


