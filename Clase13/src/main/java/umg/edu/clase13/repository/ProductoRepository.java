package umg.edu.clase13.repository;

import umg.edu.clase13.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {}