package com.example.projectname.service.serviceImpl;

import com.example.projectname.model.entity.Laptop;
import com.example.projectname.repository.LaptopRepository;
import com.example.projectname.service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LaptopServiceImpl implements LaptopService {

    @Autowired
    private LaptopRepository laptopRepository;

    @Override
    public List<Laptop> getAllLaptops() {
        return laptopRepository.findAll();
    }

    @Override
    public Laptop getLaptopById(Long id) {
        return laptopRepository.findById(id).orElseThrow(() -> new RuntimeException("Laptop not found"));
    }

    @Override
    public Laptop saveLaptop(Laptop laptop) {
        return laptopRepository.save(laptop);
    }

    @Override
    public Laptop updateLaptop(Long id, Laptop details) {
        Laptop laptop = getLaptopById(id);
        laptop.setBrand(details.getBrand());
        laptop.setModel(details.getModel());
        laptop.setPrice(details.getPrice());
        laptop.setRam(details.getRam());
        laptop.setProcessor(details.getProcessor());
        return laptopRepository.save(laptop);
    }

    @Override
    public void deleteLaptop(Long id) {
        laptopRepository.deleteById(id);
    }
}