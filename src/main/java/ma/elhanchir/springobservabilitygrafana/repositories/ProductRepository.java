package ma.elhanchir.springobservabilitygrafana.repositories;

import ma.elhanchir.springobservabilitygrafana.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
