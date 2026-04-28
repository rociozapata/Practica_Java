package rocio.almacen.service;

import org.springframework.stereotype.Service;
import rocio.almacen.converter.ProductConverter;
import rocio.almacen.dto.request.product.ProductRequest;
import rocio.almacen.dto.response.product.ProductResponse;
import rocio.almacen.model.Product;
import rocio.almacen.repository.JpaProductRepository;

@Service
public class ProductCreatorService {
    private final JpaProductRepository jpaProductRepository;

    //constructor
    public ProductCreatorService(JpaProductRepository jpaProductRepository){
        this.jpaProductRepository = jpaProductRepository;
    }

    //creo product desde un request para ser guardado por el repositorio
    // y retorno un response
    public ProductResponse create(ProductRequest request){
        Product product = ProductConverter.requestToProduct(request);
        Product save = jpaProductRepository.save(product);
        return ProductConverter.productToResponse(save);
    }
}


