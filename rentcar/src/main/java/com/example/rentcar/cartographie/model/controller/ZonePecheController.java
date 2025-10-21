package com.example.rentcar.cartographie.model.controller;

import com.example.rentcar.cartographie.model.Geometry;
import com.example.rentcar.cartographie.model.Properties;
import com.example.rentcar.cartographie.model.ZonePeche;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class ZonePecheController {

    @GetMapping("/zonesPeche")
    public Map<String, Object> getZonesPeche() {
        List<ZonePeche> features = new ArrayList<>();

        // Simulation de données (ex: zones autour du Sénégal)
        for (int i = 0; i < 10; i++) {
            ZonePeche zone = new ZonePeche();
            zone.setGeometry(new Geometry());
            zone.getGeometry().setCoordinates(new double[]{
                    -17.4 + Math.random() * 0.5, // Longitude
                    14.6 + Math.random() * 0.3   // Latitude
            });

            zone.setProperties(new Properties());
            zone.getProperties().setProductivite((int) (Math.random() * 100));
            zone.getProperties().setTemperature(25 + Math.random() * 2);
            zone.getProperties().setPecheurs((int) (Math.random() * 20));

            features.add(zone);
        }

        return Map.of(
                "type", "FeatureCollection",
                "features", features
        );
    }
}
