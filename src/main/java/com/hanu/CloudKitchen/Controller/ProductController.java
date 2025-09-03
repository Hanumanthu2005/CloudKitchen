package com.hanu.CloudKitchen.Controller;

import com.hanu.CloudKitchen.Data.Products;
import com.hanu.CloudKitchen.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getAll")
    public List<Products> getAll() {
        return productService.getAll();
    }
}
