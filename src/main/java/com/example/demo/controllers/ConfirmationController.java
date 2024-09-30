package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConfirmationController {

    @GetMapping("/confirmationaddpart")
    public String confirmAddPart() {
        return "confirmationaddpart";
    }

    @GetMapping("/confirmationaddproduct")
    public String confirmAddProduct() {
        return "confirmationaddproduct";
    }

    @GetMapping("/confirmationdeletepart")
    public String confirmDeletePart() {
        return "confirmationdeletepart";
    }

    @GetMapping("/confirmationdeleteproduct")
    public String confirmDeleteProduct() {
        return "confirmationdeleteproduct";
    }

    @GetMapping("/checkout")
    public String checkoutConfirmation() {
        return "checkout";
    }

    @GetMapping("/confirmationUpdatePart")
    public String confirmUpdatePart() {
        return "confirmationUpdatePart";
    }

    @GetMapping("/confirmationUpdateProduct")
    public String confirmUpdateProduct() {
        return "confirmationUpdateProduct";
    }
}
