package controller;

import domain.Upis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.UpisService;

import java.util.List;

@RestController
@RequestMapping("/upisi")
public class UpisController {
    @Autowired
    UpisService service;

    @GetMapping
    public List<Upis> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Upis getOne(@PathVariable Long id) {
        return service.findById(id);
    }
}
