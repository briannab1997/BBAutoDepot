package com.example.demo.controllers;

import com.example.demo.domain.Cart;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuyProductController {
    private final ProductService productService;

    @Autowired
    public BuyProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/buyNowProduct")
    public String buyNowProduct(@RequestParam("productID") Long productId, HttpSession session) {
        Product product = productService.findById(productId);
        if (product == null || product.getInventory() <= 0) {
            session.setAttribute("errorMessage", "Cannot purchase product. Inventory is 0.");
            return "redirect:/mainscreen";
        }

        product.setInventory(product.getInventory() - 1);
        productService.save(product);
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        cart.addProduct(product);
        return "redirect:/confirmationaddproduct";
    }
}
