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
        if (product != null && product.getInventory() > 0) {
            product.setInventory(product.getInventory() - 1);
            productService.save(product);
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            cart.addProduct(product);
        }
        return "redirect:/confirmationaddproduct";
    }

    @PostMapping("/removeProductFromCart")
    public String removeProductFromCart(@RequestParam("productID") Long productId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            Product product = productService.findById(productId);
            if (product != null) {
                Integer currentQuantity = cart.getProductItems().get(product);
                if (currentQuantity != null && currentQuantity > 0) {
                    cart.decrementProductQuantity(product);
                    product.setInventory(product.getInventory() + 1);
                    productService.save(product);
                    if (!cart.getProductItems().containsKey(product) || cart.getProductItems().get(product) == 0) {
                        cart.removeProduct(product);
                    }
                }
            }
        }
        return "redirect:/cart";
    }
}
