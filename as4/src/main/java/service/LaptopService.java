package com.example.projectname.service;

import com.example.projectname.model.entity.Laptop;
import java.util.List;

public interface LaptopService {
    List<Laptop> getAllLaptops();
    Laptop getLaptopById(Long id);
    Laptop saveLaptop(Laptop laptop);
    Laptop updateLaptop(Long id, Laptop laptopDetails);
    void deleteLaptop(Long id);
}