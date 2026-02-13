package com.example.projectname.controller;

import com.example.projectname.model.entity.Laptop;
import com.example.projectname.service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/laptops")
public class LaptopController {

    @Autowired
    private LaptopService laptopService;

    @GetMapping
    public List<Laptop> getAll() {
        return laptopService.getAllLaptops();
    }

    @PostMapping
    public Laptop create(@RequestBody Laptop laptop) {
        return laptopService.saveLaptop(laptop);
    }

    @GetMapping("/{id}")
    public Laptop getById(@PathVariable Long id) {
        return laptopService.getLaptopById(id);
    }

    @PutMapping("/{id}")
    public Laptop update(@PathVariable Long id, @RequestBody Laptop laptop) {
        return laptopService.updateLaptop(id, laptop);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        laptopService.deleteLaptop(id);
    }
}