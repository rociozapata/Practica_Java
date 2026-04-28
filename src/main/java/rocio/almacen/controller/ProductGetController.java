package rocio.almacen.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rocio.almacen.converter.ProductConverter;
import rocio.almacen.dto.response.product.ProductResponse;
import rocio.almacen.model.Product;
import rocio.almacen.service.ProductFinderService;

@RestController
@RequestMapping("/api/products")
public class ProductGetController {
    private final ProductFinderService productFinderService;

    //constructor
    public ProductGetController(ProductFinderService productFinderService) {
        this.productFinderService = productFinderService;
    }

    //Instancio e inicializo el response desde la entidad que devuelve el service
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> find(@PathVariable Long id){
        Product product = productFinderService.find(id);
        ProductResponse productResponse = ProductConverter.productToResponse(product);
        return ResponseEntity.ok(productResponse);
    }
}
