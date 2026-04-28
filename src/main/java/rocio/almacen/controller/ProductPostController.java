package rocio.almacen.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rocio.almacen.dto.request.product.ProductRequest;
import rocio.almacen.dto.response.product.ProductResponse;
import rocio.almacen.service.ProductCreatorService;

@RestController
@RequestMapping("/api/products")
public class ProductPostController {
    private final ProductCreatorService productCreatorService;

    public ProductPostController(ProductCreatorService productCreatorService){
        this.productCreatorService = productCreatorService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request){
        ProductResponse response = productCreatorService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
        //la funcion body debe ser anidada, por eso uso el HttpStatus.created. el .ok no funciona con body
    }

}
