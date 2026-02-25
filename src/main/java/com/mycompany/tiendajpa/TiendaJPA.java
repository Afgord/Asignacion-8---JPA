/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiendajpa;

/**
 *
 * @author cmartinez
 */
public class TiendaJPA {

    public static void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();
        
        Producto p1 = new Producto(0, "Papitas", 19.90);
        Producto p2 = new Producto(0, "Gansito", 25.00);
        Producto p3 = new Producto(0, "Coca-Cola", 22.00);
        Producto p4 = new Producto(0, "Yakult", 27.50);
        
        productoDAO.insertar(p1);
        productoDAO.insertar(p2);
        productoDAO.insertar(p3);
        productoDAO.insertar(p4);
        
        Producto pbuscado = productoDAO.buscar(1);
        System.out.println("Producto encontrado: "+ pbuscado.getNombre());
        
        pbuscado.setPrecio(26.90);
        productoDAO.actualizar(p1);
        
        productoDAO.eliminar(4);
    }
}
