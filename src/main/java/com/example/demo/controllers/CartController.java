package com.example.demo.controllers;

import com.example.demo.domain.Cart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {
    private final PartService partService;
    private final ProductService productService;

    @Autowired
    public CartController(PartService partService, ProductService productService) {
        this.partService = partService;
        this.productService = productService;
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        model.addAttribute("cart", cart);
        return "cart";
    }

    @PostMapping("/removePartFromCart")
    public String removeFromCart(@RequestParam Long partID, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            Part part = partService.findById(partID);
            if (part != null) {
                cart.removePart(part);
                part.setInventory(part.getInventory() + 1);
                partService.save(part);
            }
        }
        return "redirect:/cart";
    }

    @PostMapping("/addPartToCart")
    public String addPartToCart(@RequestParam Long partID, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        Part part = partService.findById(partID);
        if (part != null) {
            cart.addPart(part);
        }
        return "redirect:/cart";
    }

    @PostMapping("/addProductToCart")
    public String addProductToCart(@RequestParam Long productID, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        Product product = productService.findById(productID);
        if (product != null) {
            cart.addProduct(product);
        }
        return "redirect:/cart";
    }

    @PostMapping("/checkoutCart")
    public String checkout(HttpSession session) {
        return "redirect:/processCheckout";
    }
}
