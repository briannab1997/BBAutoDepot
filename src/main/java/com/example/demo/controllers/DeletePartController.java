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
public class DeletePartController {
    private final PartService partService;

    @Autowired
    public DeletePartController(PartService partService) {
        this.partService = partService;
    }

    @PostMapping("/deletePart")
    public String removePart(@RequestParam("partID") Long id, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null) {
            Part part = partService.findById(id);

            if (part != null) {
                Integer quantityInCart = cart.getPartItems().get(part);

                if (quantityInCart != null && quantityInCart > 0) {
                    cart.decrementPartQuantity(part);

                    if (cart.getPartItems().get(part) == null || cart.getPartItems().get(part) == 0) {
                        cart.removePart(part);
                    }

                    part.setInventory(part.getInventory() + quantityInCart);
                    partService.save(part);
                }
            }
        }

        partService.deleteById(id);

        return "redirect:/confirmationdeletepart";
    }
}
