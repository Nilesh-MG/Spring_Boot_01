package org.example.example_springboot_ecom01.service;

import org.example.example_springboot_ecom01.model.Product;
import org.example.example_springboot_ecom01.repo.Product_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class Product_Service {
    @Autowired
    public Product_Repo productRepo;
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }


    public Product getProductById(int id) {
        /*return productRepo.findById(id).orElse(null);*/
        return productRepo.findById(id).orElse(new Product(-1));
    }

    public Product addorUpdateProduct(Product product, MultipartFile image) throws IOException {
        if(image != null && !image.isEmpty()){
            product.setImageName(image.getOriginalFilename());
            product.setImageType(image.getContentType());
            product.setImageData(image.getBytes());
        }


        return productRepo.save(product);
    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }
    public List<Product> searchProducts(String keyword) {
        return productRepo.searchProducts(keyword);
    }
}
