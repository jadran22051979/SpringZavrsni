package service;

import domain.Polaznik;
import dto.PolaznikDTO;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.PolaznikRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class PolaznikService {
    @Autowired
    private PolaznikRepository repo;

    public List<Polaznik> findAll() {
        return repo.findAll();
    }

    public Polaznik findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Polaznik ne postoji"));
    }
}
