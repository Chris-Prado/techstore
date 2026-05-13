package techstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import techstore.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}