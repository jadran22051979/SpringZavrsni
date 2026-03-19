package service;

import domain.Upis;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.UpisRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class UpisService {
    @Autowired
    private UpisRepository repo;

    public List<Upis> findAll() {
        return repo.findAll();
    }

    public Upis findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Upis ne postoji"));
    }
}
