package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.domain.Cart;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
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
    public String listParts(Model theModel,
                            @RequestParam(value = "partkeyword", required = false) String partkeyword,
                            @RequestParam(value = "productkeyword", required = false) String productkeyword,
                            HttpSession session) {
        List<Part> partList = partService.listAll(partkeyword);
        theModel.addAttribute("parts", partList);
        theModel.addAttribute("partkeyword", partkeyword);
        theModel.addAttribute("partNotFound", partList.isEmpty() && partkeyword != null && !partkeyword.isEmpty());

        List<Product> productList = productService.listAll(productkeyword);
        theModel.addAttribute("products", productList);
        theModel.addAttribute("productkeyword", productkeyword);
        theModel.addAttribute("productNotFound", productList.isEmpty() && productkeyword != null && !productkeyword.isEmpty());

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        theModel.addAttribute("cart", cart);

        return "mainscreen";
    }

    @GetMapping("/clear")
    public String clear(HttpSession session) {
        session.removeAttribute("errorMessage");
        session.removeAttribute("partkeyword");
        session.removeAttribute("productkeyword");
        return "redirect:/mainscreen";
    }
}
