package com.example.demo.controllers;

import com.example.demo.service.PartService;
import org.springframework.stereotype.Controller;

@Controller
public class AddPartController {
    private final PartService partService;

    public AddPartController(PartService partService) {
        this.partService = partService;
    }

}
