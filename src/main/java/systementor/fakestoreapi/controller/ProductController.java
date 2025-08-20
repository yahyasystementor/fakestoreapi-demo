package systementor.fakestoreapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import systementor.fakestoreapi.ApiRequest;
import systementor.fakestoreapi.repository.ProductRepository;

import java.io.IOException;


@RestController
public class ProductController {



    @Autowired
    ProductRepository productRepository;
    ApiRequest apiRequest;

    public ProductController(ProductRepository productRepository, ApiRequest apiRequest) {
        this.productRepository = productRepository;
        this.apiRequest = apiRequest;
    }


    @GetMapping("/fetch")
    public ResponseEntity<?> fetchProducts() throws IOException {
        apiRequest.fetchAndSaveItems();
        return ResponseEntity.ok().body(productRepository.findAll());
    }


}
