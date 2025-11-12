package services;
/**
 * Implementación del servicio de productos
 * Proporciona datos de ejemplo para demostración
 * Autor: ITQ
 */

import models.Producto;

import java.util.Arrays;
import java.util.List;

public class ProductosServicesImpl implements ProductoServices {
    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, "Laptop", "Tecnología", 1200.00),
                new Producto(2L, "Mouse", "Tecnología", 25.50),
                new Producto(3L, "Teclado", "Tecnología", 45.00),
                new Producto(4L, "Monitor", "Tecnología", 300.00),
                new Producto(5L, "Silla", "Oficina", 150.00)
        );
    }
}
