package com.example.touristguideapi.service;
import com.example.touristguideapi.model.TouristAttraction;
import com.example.touristguideapi.repository.TouristRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TouristService {

    private final TouristRepository repository;


    public TouristService(TouristRepository repository) {
        this.repository = repository;

    }

    public List <TouristAttraction> getAllAttraction() {
        return repository.getAttractions();
    }

    public TouristAttraction getAttractionsByName(String name) {
         return repository.getAttractionsByName(name);
    }

    public TouristAttraction addAttraction( TouristAttraction attraction ) {
        return repository.addAttraction(attraction);
    }

    public TouristAttraction deleteAttraction(String name) {
        return repository.deleteAttraction(name);
    }

    public TouristAttraction updateAttractions(String name, String description, TouristAttraction updated) {
        return repository.updateAttraction(name, updated);
    }
}
