package techstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import techstore.entity.Producto;
import techstore.repository.ProductoRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // LISTAR TODOS
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // GUARDAR PRODUCTO
    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Optional<Producto> buscarProducto(@PathVariable Long id) {
        return productoRepository.findById(id);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id,
                                       @RequestBody Producto productoActualizado) {

        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto == null) {
            return null;
        }

        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setStock(productoActualizado.getStock());
        producto.setActivo(productoActualizado.getActivo());

        return productoRepository.save(producto);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {

        productoRepository.deleteById(id);

        return "Producto eliminado";
    }
}
