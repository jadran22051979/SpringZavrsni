package controller;

import domain.ProgramObrazovanja;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.ProgramObrazovanjaService;

import java.util.List;

@RestController
@RequestMapping("/programi")
public class ProgramObrazovanjaController {
    @Autowired
    ProgramObrazovanjaService service;

    @GetMapping
    public List<ProgramObrazovanja> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProgramObrazovanja getOne(@PathVariable Long id) {
        return service.findById(id);
    }
}
