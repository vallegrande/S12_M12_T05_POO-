package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Producto;
import vallegrande.edu.pe.model.ProductoDAO;

import java.util.List;

public class ProductoController {
    private ProductoDAO dao;

    public ProductoController() {
        dao = new ProductoDAO();
    }

    // Listar todos los productos
    public List<Producto> obtenerProductos() {
        try {
            return dao.listar();
        } catch (Exception e) {
            System.out.println("Error al listar productos: " + e.getMessage());
            return null;
        }
    }

    // Insertar producto
    public boolean insertarProducto(Producto producto) {
        try {
            return dao.insertar(producto);
        } catch (Exception e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    // Eliminar producto por ID
    public boolean eliminarProducto(int id) {
        try {
            return dao.eliminar(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    // Actualizar producto
    public boolean actualizarProducto(Producto producto) {
        try {
            return dao.actualizar(producto);
        } catch (Exception e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // Buscar producto por ID
    public Producto buscarProducto(int id) {
        try {
            return dao.buscarPorId(id);
        } catch (Exception e) {
            System.out.println("Error al buscar producto: " + e.getMessage());
            return null;
        }
    }
}
