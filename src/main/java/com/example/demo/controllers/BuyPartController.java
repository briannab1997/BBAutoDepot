package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Cart;
import com.example.demo.service.PartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuyPartController {
    private final PartService partService;

    @Autowired
    public BuyPartController(PartService partService) {
        this.partService = partService;
    }

    @PostMapping("/buyNowPart")
    public String buyNowPart(@RequestParam("partID") Long partId, HttpSession session) {
        Part part = partService.findById(partId);
        if (part != null && part.getInventory() > 0) {
            part.setInventory(part.getInventory() - 1);
            partService.save(part);
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            cart.addPart(part);
        }
        return "redirect:/cart";
    }

    @PostMapping("/removePartFromCart")
    public String removeFromCart(@RequestParam("partID") Long partId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            Part part = partService.findById(partId);
            if (part != null) {
                Integer quantityInCart = cart.getPartItems().get(part);
                if (quantityInCart != null && quantityInCart > 0) {
                    cart.decrementPartQuantity(part);
                    part.setInventory(part.getInventory() + 1);
                    partService.save(part);
                    if (!cart.getPartItems().containsKey(part) || cart.getPartItems().get(part) == 0) {
                        cart.removePart(part);
                    }
                }
            }
        }
        return "redirect:/cart";
    }
}
