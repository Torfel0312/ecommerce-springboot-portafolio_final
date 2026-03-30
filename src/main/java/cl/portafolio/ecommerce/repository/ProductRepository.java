package cl.portafolio.ecommerce.repository;

import cl.portafolio.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
