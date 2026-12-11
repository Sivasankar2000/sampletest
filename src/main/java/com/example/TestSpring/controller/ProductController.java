package com.example.TestSpring.controller;

import com.example.TestSpring.model.Product;
import com.example.TestSpring.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @PostMapping("/product")
    public Product save(@RequestBody Product product){
        return productRepository.save(product);
    }

    @GetMapping("/ListProducts")
    public List<Product> getAll(){
        return productRepository.findAll();
    }


    //Request param
//    @DeleteMapping("/remove")
//    public void deleteProduct(@RequestParam Long id){
//        Optional<Product> product=productRepository.findById(id);
//        if(product.isPresent()){
//            productRepository.delete(product.get());
//
//        }else {
//            System.out.println("Products with this id "+id +" not exists");
//        }
//    }

    @DeleteMapping("/remove")
    public ResponseEntity<String> deleteProduct(@RequestParam Long id) {

        if (!productRepository.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Product does not exist");
        }

        productRepository.deleteById(id);

        return ResponseEntity
                .ok("Product deleted successfully");
    }
}
