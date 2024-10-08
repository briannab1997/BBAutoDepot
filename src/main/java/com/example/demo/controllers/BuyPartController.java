package com.example.demo.controllers;

import com.example.demo.domain.Cart;
import com.example.demo.domain.Part;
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
    public String buyNowPart(@RequestParam("partID") Long partID, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        Part part = partService.findById(partID);
        if (part != null) {
            if (part.getInventory() > 0) {
                cart.addPart(part);
                part.setInventory(part.getInventory() - 1);
                try {
                    partService.save(part);
                } catch (IllegalArgumentException e) {
                    session.setAttribute("errorMessage", e.getMessage());
                    return "redirect:/mainscreen";
                }
            } else {
                session.setAttribute("errorMessage", "Cannot add to cart. Inventory is 0.");
                return "redirect:/mainscreen";
            }
        }

        return "redirect:/confirmationaddpart";
    }
}
