package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.repositories.InhousePartRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parts")
public class BuyPartController {

    private final InhousePartRepository inhousePartRepository;

    public BuyPartController(InhousePartRepository inhousePartRepository) {
        this.inhousePartRepository = inhousePartRepository;
    }

    @GetMapping("/{id}")
    public InhousePart getPart(@PathVariable long id) {
        return inhousePartRepository.findById(id).orElse(null);
    }

    @PostMapping
    public InhousePart addPart(@RequestBody InhousePart part) {
        return inhousePartRepository.save(part);
    }
}
