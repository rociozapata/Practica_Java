package rocio.almacen.converter;

import rocio.almacen.dto.request.product.ProductRequest;
import rocio.almacen.dto.response.product.ProductResponse;
import rocio.almacen.model.Product;

public class ProductConverter {

    //los metodos static no necesitan estar declarados donde se vayan a usar
    // transformo el request que recibo del controller a entidad
    public static Product requestToProduct (ProductRequest request){
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        return product;
    }

    //transformo la entidad a response
    public static ProductResponse productToResponse (Product product){
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());
        return response;
    }
}
