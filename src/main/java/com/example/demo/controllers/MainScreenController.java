package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MainScreenController {

    private final PartService partService;
    private final ProductService productService;

    @Autowired
    public MainScreenController(PartService partService, ProductService productService) {
        this.partService = partService;
        this.productService = productService;
    }

    @GetMapping("/mainscreen")
    public String listPartsAndProducts(Model theModel,
                                       @RequestParam(value = "partkeyword", required = false) String partkeyword,
                                       @RequestParam(value = "productkeyword", required = false) String productkeyword) {
        List<Part> partList = partService.findAll();
        theModel.addAttribute("parts", partList.subList(0, Math.min(partList.size(), 5)));
        theModel.addAttribute("partkeyword", partkeyword);

        List<Product> productList = productService.findAll();
        theModel.addAttribute("products", productList);
        theModel.addAttribute("productkeyword", productkeyword);

        return "mainscreen";
    }
}
