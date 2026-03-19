package controller;

import domain.Polaznik;
import dto.PolaznikDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.PolaznikService;

import java.util.List;

@RestController
@RequestMapping("/polaznici")
public class PolaznikController {
    @Autowired
    private PolaznikService service;

    @GetMapping
    public List<Polaznik> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Polaznik getOne(@PathVariable Long id) {
        return service.findById(id);
    }


}


