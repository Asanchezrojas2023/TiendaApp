/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.tienda;

import com.tienda.dao.ProductoDao;
import com.tienda.model.Producto;

public class Main {
    public static void main(String[] args) {
        ProductoDao dao = new ProductoDao();

        // Insertar producto
        dao.insertarProducto(new Producto("Mouse Gamer", 75000, 10));

        // Listar productos
        System.out.println("📋 Lista de productos:");
        dao.listarProductos().forEach(System.out::println);

        // Actualizar producto (ID 1 como ejemplo)
        dao.actualizarProducto(new Producto(1, "Mouse Gamer RGB", 85000, 12));

        // Eliminar producto (ID 1 como ejemplo)
        dao.eliminarProducto(1);
    }
}
