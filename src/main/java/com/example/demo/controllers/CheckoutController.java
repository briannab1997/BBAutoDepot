package com.example.demo.controllers;

import com.example.demo.domain.Cart;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CheckoutController {

    @PostMapping("/processCheckout")
    public String processCheckout(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            cart.clearCart();
        }
        return "redirect:/confirmationPurchase";
    }
}
