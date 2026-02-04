package com.example.touristguideapi.repository;

import com.example.touristguideapi.model.TouristAttraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


@Repository
public class TouristRepository {

    private ArrayList <TouristAttraction> attractions = new ArrayList <>();

    public TouristRepository() {
        attractions.add(new TouristAttraction("Runde taarn" , "Verdens højeste bygning"));
        attractions.add(new TouristAttraction("Den Lille Havfrue" , "En baddie lavet af sten"));
        attractions.add(new TouristAttraction("Kongens Have" , "Topgunn der mistede kærligheden"));

    }

    public ArrayList <TouristAttraction> getAttractions() {
        return attractions;
    }

    public TouristAttraction getAttractionsByName(String name) {
        for (TouristAttraction touristAttraction : attractions) {
            if ( touristAttraction.getName().equalsIgnoreCase(name) ) {
                return touristAttraction;
            }
        }
        return null;
    }

    public TouristAttraction addAttraction(TouristAttraction attraction) {
        attractions.add(attraction);
        return attraction;
    }

    public TouristAttraction updateAttraction(String name , TouristAttraction updated) {
        for (int i = 0 ; i < attractions.size() ; i++) {
            if ( attractions.get(i).getName().equalsIgnoreCase(name)) {
                TouristAttraction existing = attractions.get(i);
                existing.setDescription(updated.getDescription());
                return existing;
            }
        }
        return null;
    }

    public TouristAttraction deleteAttraction(String name) {
        for (int i = 0 ; i < attractions.size() ; i++) {
            if (attractions.get(i).getName().equalsIgnoreCase(name)) {
                ;
                return attractions.remove(i);
            }
        }
        return null;
    }

}