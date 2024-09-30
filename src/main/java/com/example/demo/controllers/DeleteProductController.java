package com.example.demo.controllers;

import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DeleteProductController {

    private final ProductService productService;

    @Autowired
    public DeleteProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/deleteProduct")
    public String deleteProduct(@RequestParam("productID") Long id) {
        productService.deleteById(id);
        return "redirect:/confirmationdeleteproduct";
    }
}
