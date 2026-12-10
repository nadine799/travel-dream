package com.example.travel.dream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class TripController {

    private final BookingRepository bookingRepository;

    public TripController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/api/trips")
    public List getTrips() {
        return List.of(
                Map.of("region", "Nord", "title", "Tunis, la Médina", "price", "180 DT", "description", "Souks, mosquée Zitouna et maisons d'hôtes restaurées.", "image", "/image/tunisie.jpg"),
                Map.of("region", "Nord", "title", "Sidi Bou Saïd", "price", "210 DT", "description", "Ruelles blanches, portes bleues et vue sur le golfe.", "image", "/image/sidi bou said.jpg"),
                Map.of("region", "Nord", "title", "Bizerte", "price", "240 DT", "description", "Vieux port, plages et lac d'Ichkeul.", "image", "/image/bizert (2).jpg"),
                Map.of("region", "Nord", "title", "Tabarka", "price", "290 DT", "description", "Plongée, forêts de chêne-liège et fort génois.", "image", "/image/tbarka.jpg"),
                Map.of("region", "Nord", "title", "Hammamet", "price", "320 DT", "description", "Plages, médina et jardins de jasmin.", "image", "/image/hamamet.jpg"),
                Map.of("region", "Nord", "title", "Sousse", "price", "300 DT", "description", "Perle du Sahel, médina historique et plages dorées.", "image", "/image/hamamet.jpg"),
                Map.of("region", "Nord", "title", "Monastir", "price", "280 DT", "description", "Ribat historique, marina et mer turquoise.", "image", "/image/bizert (2).jpg"),
                Map.of("region", "Nord", "title", "Kairouan", "price", "190 DT", "description", "La plus ancienne mosquée du Maghreb et les makrouds frais.", "image", "/image/kerwam.jpg"),
                Map.of("region", "Sud", "title", "Djerba", "price", "450 DT", "description", "Plages blanches, Houmt Souk et artisanat.", "image", "/image/jerba.jpg"),
                Map.of("region", "Sud", "title", "Tozeur", "price", "380 DT", "description", "Oasis de palmiers et Chott el-Jrid.", "image", "/image/touzer.jpg"),
                Map.of("region", "Sud", "title", "Douz", "price", "410 DT", "description", "Porte du désert, dunes de sable et balades en dromadaire.", "image", "/image/touzer.jpg"),
                Map.of("region", "Sud", "title", "Matmata", "price", "350 DT", "description", "Maisons troglodytes uniques et paysages du Sud.", "image", "/image/jerba.jpg")
        );
    }

    @PostMapping("/api/book")
    public Map bookTrip(@RequestBody Map data) {
        Booking b = new Booking();
        b.setDestination((String) data.get("destination"));
        b.setHotelCategory((String) data.get("hotelCategory"));
        b.setClientName((String) data.get("clientName"));
        b.setClientEmail((String) data.get("clientEmail"));
        bookingRepository.save(b);

        return Map.of("message", "Merci " + b.getClientName() + " ! Votre réservation pour " + b.getDestination() + " (" + b.getHotelCategory() + ") est enregistrée.");
    }

    @GetMapping("/api/bookings")
    public List getAllBookings() {
        return bookingRepository.findAll();
    }
}