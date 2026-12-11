package com.example.travel.dream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class TripController {

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/api/trips")
    public List getTrips() {
        return List.of(
                Map.of(
                        "id", 1,
                        "title", "Tunis, la Médina",
                        "region", "Nord",
                        "price", "180 DT",
                        "image", "image/tunisie madina.webp",
                        "description", "Découvrez les souks historiques, les palais et l'architecture authentique de la capitale."
                ),
                Map.of(
                        "id", 2,
                        "title", "Sidi Bou Saïd",
                        "region", "Nord",
                        "price", "220 DT",
                        "image", "image/sidi bou said.jpg",
                        "description", "Flânez dans les ruelles bleues et blanches face au golfe de Tunis."
                ),
                Map.of(
                        "id", 3,
                        "title", "Bizerte",
                        "region", "Nord",
                        "price", "160 DT",
                        "image", "image/bizert (2).jpg",
                        "description", "Profitez du Vieux Port, des plages sauvages et du Cap Blanc."
                ),
                Map.of(
                        "id", 4,
                        "title", "Tabarka",
                        "region", "Nord",
                        "price", "190 DT",
                        "image", "image/tbarka.jpg",
                        "description", "Entre mer turquoise, récifs de corail et forêts verdoyantes de Khroumirie."
                ),
                Map.of(
                        "id", 5,
                        "title", "Hammamet",
                        "region", "Nord",
                        "price", "210 DT",
                        "image", "image/hamamet.jpg",
                        "description", "Détente au bord des plages dorées et visite de la médina fortifiée."
                ),
                Map.of(
                        "id", 6,
                        "title", "Sousse",
                        "region", "Nord",
                        "price", "195 DT",
                        "image", "image/souse.jpg",
                        "description", "La perle du Sahel avec sa médina classée à l'UNESCO et Port El Kantaoui."
                ),
                Map.of(
                        "id", 7,
                        "title", "Monastir",
                        "region", "Nord",
                        "price", "175 DT",
                        "image", "image/monastir.webp",
                        "description", "Explorez le célèbre Ribat, la marina et les eaux calmes du littoral."
                ),
                Map.of(
                        "id", 8,
                        "title", "Kairouan",
                        "region", "Sud",
                        "price", "150 DT",
                        "image", "image/kerwam.jpg",
                        "description", "Plongez dans l'histoire de la Grande Mosquée et des bassins des Aghlabides."
                ),
                Map.of(
                        "id", 9,
                        "title", "Djerba",
                        "region", "Sud",
                        "price", "240 DT",
                        "image", "image/jerba.jpg",
                        "description", "L'île des rêves : plages paradisiaques, Djerbahood et villages traditionnels."
                ),
                Map.of(
                        "id", 10,
                        "title", "Tozeur",
                        "region", "Sud",
                        "price", "230 DT",
                        "image", "image/tozeur.jpg",
                        "description", "Oasis majestueuse aux portes du désert, palmeraies et canyons de Chebika."
                ),
                Map.of(
                        "id", 11,
                        "title", "Douz",
                        "region", "Sud",
                        "price", "200 DT",
                        "image", "image/douz.jpg",
                        "description", "La porte du Sahara pour des excursions à dos de dromadaire et nuits sous les étoiles."
                ),
                Map.of(
                        "id", 12,
                        "title", "Matmata",
                        "region", "Sud",
                        "price", "170 DT",
                        "image", "image/matmata.webp",
                        "description", "Paysages lunaires uniques et maisons troglodytes creusées dans la roche."
                )
        );
    }

    @PostMapping("/api/book")
    public Map bookTrip(@RequestBody Booking booking) {
        Booking saved = bookingRepository.save(booking);
        return Map.of(
                "message", "Réservation confirmée pour " + saved.getDestination() + " !",
                "booking", saved
        );
    }

    @GetMapping("/api/bookings")
    public List getBookings() {
        return bookingRepository.findAll();
    }
}