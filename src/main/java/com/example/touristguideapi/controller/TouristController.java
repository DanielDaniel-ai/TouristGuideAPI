package com.example.touristguideapi.controller;
import com.example.touristguideapi.model.TouristAttraction;
import com.example.touristguideapi.service.TouristService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attractions")
public class TouristController {
    private TouristService service;

    public TouristController(TouristService service) {
        this.service = service;
    }

    @GetMapping ()
    public ResponseEntity <List<TouristAttraction>> getAttractions( ) {
        List <TouristAttraction> attractions = service.getAllAttraction();
        return new ResponseEntity<>(attractions , HttpStatus.OK);
    }

    @GetMapping ( "/{name}" )
    public ResponseEntity <TouristAttraction> getAttractionByName( @PathVariable String name ) {
        TouristAttraction attractions = service.getAttractionsByName(name);
        return new ResponseEntity<>(attractions , HttpStatus.OK);
    }

    @PostMapping( "/add" )
    public ResponseEntity <TouristAttraction> addAttraction( @RequestBody TouristAttraction attraction ) {
        TouristAttraction attractions = service.addAttraction(attraction);
        return new ResponseEntity<>(attractions , HttpStatus.OK);
    }

    @PostMapping( "/update" )
    public ResponseEntity <TouristAttraction> updateAttraction(@RequestBody TouristAttraction updated) {
        TouristAttraction attraction = service.updateAttractions(updated.getName(), updated.getDescription() , updated);
        if (attraction == null) return new ResponseEntity <>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(attraction, HttpStatus.OK);
    }

    @PostMapping( "/delete/{name}" )
    public ResponseEntity <TouristAttraction> deleteAttraction(@PathVariable String name) {
        TouristAttraction deleted = service.deleteAttraction(name);

        if (deleted == null) {
            return new ResponseEntity <>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(deleted, HttpStatus.OK);
    }

}




