package com.ecommerce.Contoller;

import com.ecommerce.DTO.ProductResponseDTO;
import com.ecommerce.Entity.ProductEntity;
import com.ecommerce.Repository.ProductRepository;
import com.ecommerce.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    private final ProductService productservice;
    private final ProductRepository productRepository;

    ProductController(ProductService productservice, ProductRepository productRepository){
        this.productservice= productservice;
        this.productRepository = productRepository;
    }
    @GetMapping("/api/product")
    public List<ProductResponseDTO> getProducts(){
        return productservice.getProduct();
    }

    @GetMapping("/api/product/{id}")
    public Optional<ProductEntity> getProductById(@PathVariable int id){
        return productservice.getById(id);
    }

    @PostMapping("/api/product")
    public ProductEntity postProduct(@Valid @RequestBody ProductEntity product){
        return productservice.addProduct(product);
    }

    @PutMapping("/api/product")
    public ProductEntity updateProduct(@RequestBody ProductEntity product){
        return productservice.updateProduct(product.getId(),product);
    }

    @DeleteMapping("/api/product/{id}")
    public String deleteProduct(@PathVariable Integer id){
        return productservice.deleteProduct(id);
    }

   /* @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handler(RuntimeException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }*/
    //added in global exceptional handler
}
