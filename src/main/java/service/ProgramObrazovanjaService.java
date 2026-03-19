package service;

import domain.ProgramObrazovanja;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.ProgramObrazovanjaRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class ProgramObrazovanjaService {
    @Autowired
    ProgramObrazovanjaRepository repo;

    public List<ProgramObrazovanja> findAll() {
        return repo.findAll();
    }

    public ProgramObrazovanja findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Program ne postoji"));
    }
}
