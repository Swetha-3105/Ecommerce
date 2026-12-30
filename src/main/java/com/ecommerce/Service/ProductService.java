package com.ecommerce.Service;

import com.ecommerce.DTO.ProductResponseDTO;
import com.ecommerce.Entity.ProductEntity;
import com.ecommerce.Exception.ProductNotFound;
import com.ecommerce.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private ProductRepository productRepository;
    ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public List<ProductResponseDTO> getProduct(){
        List<ProductEntity> product= productRepository.findAll();
        return product.stream().map(this::convertToDTO).toList();
    }

    public Optional<ProductEntity> getById(int id){
        return productRepository.findById(id);
    }

    public ProductEntity addProduct(ProductEntity product){
        return productRepository.save(product);
    }

    @Transactional
    public ProductEntity updateProduct(Integer id, ProductEntity updatedPro){
        ProductEntity existingPro = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product Not Found"));
        existingPro.setName(updatedPro.getName());
        existingPro.setPrice(updatedPro.getPrice());
        return productRepository.save(existingPro);
    }

    public String deleteProduct(Integer id){
        ProductEntity existingPro = productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFound("Product Not Found"));
        productRepository.deleteById(id);
        return "Product Deleted: "+existingPro.getName();
    }

    public ProductResponseDTO convertToDTO(ProductEntity product) {

        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());

        return dto;
    }
}
