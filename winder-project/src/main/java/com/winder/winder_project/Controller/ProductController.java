package com.winder.winder_project.Controller;

import com.winder.winder_project.Model.Product;
import com.winder.winder_project.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @RequestMapping("/")
    public String test() {
        return "This is just for test";
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getAllProducts();
    }
}
