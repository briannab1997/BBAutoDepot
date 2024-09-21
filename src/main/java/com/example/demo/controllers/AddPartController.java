package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Cart;
import com.example.demo.service.PartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

import java.util.logging.Logger;

@Controller
public class AddPartController {

    private final PartService partService;
    private static final Logger logger = Logger.getLogger(AddPartController.class.getName());

    public AddPartController(PartService partService) {
        this.partService = partService;
    }

    @PostMapping("/removePart")
    public String removePart(@RequestParam("partID") Long id, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            Part part = partService.findById(id);
            if (part != null) {
                int quantityRemoved = cart.getItems().getOrDefault(part, 0);
                cart.decrementPartQuantity(part);
                part.setInventory(part.getInventory() + quantityRemoved);
                partService.save(part);
                logger.info("Removing part: " + part.getName());
                session.setAttribute("cart", cart);
            } else {
                logger.warning("Part with ID " + id + " not found.");
            }
        } else {
            logger.warning("Cart is empty/null while removing part.");
        }
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            model.addAttribute("cart", cart);
            logger.info("Cart items: " + cart.getItems());
        } else {
            logger.warning("Cart is empty/null while loading cart view.");
            model.addAttribute("cart", new Cart());
        }
        return "cart";
    }

    @PostMapping("/buyNow")
    public String buyNow(@RequestParam("partID") Long id, HttpSession session) {
        Part part = partService.findById(id);
        if (part != null && part.getInventory() > 0) {
            part.setInventory(part.getInventory() - 1);
            partService.save(part);

            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            cart.addPart(part);
            logger.info("Added to cart: " + part.getName());
        } else {
            logger.warning("Part out of stock: " + id);
        }
        return "redirect:/cart";
    }
}
