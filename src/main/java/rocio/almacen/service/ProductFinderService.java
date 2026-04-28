package rocio.almacen.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import rocio.almacen.exception.ProductNotFoundException;
import rocio.almacen.model.Product;
import rocio.almacen.repository.JpaProductRepository;

@Service
public class ProductFinderService {
    private final JpaProductRepository jpaProductRepository;

    public ProductFinderService(JpaProductRepository jpaProductRepository){
        this.jpaProductRepository = jpaProductRepository;
    }

    public Product find(Long id){
        return jpaProductRepository.findById(id) //funcion de JPA
                .orElseThrow( () -> new ProductNotFoundException(id)); //function anonima o lambda
    }
}
