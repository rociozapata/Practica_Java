package rocio.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rocio.almacen.model.Product;

@Repository
public interface JpaProductRepository extends
        JpaRepository<Product, Long> , JpaSpecificationExecutor<Product> {
}
