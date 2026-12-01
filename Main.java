// 8. Classe Main couvrant les 5 tests demandés
public class Main {
    public static void main(String[] args) {
        ServiceVol vol = new ServiceVol(true);
        ServiceHotel hotel = new ServiceHotel(true);
        ServicePaiement paiement = new ServicePaiement(2500.0);
        FacadeReservation facade = new FacadeReservation(vol, hotel, paiement);

        // Test 1 : toutes les disponibilités confirmées et paiement suffisant
        facade.reserverVoyage("AT740 - Fès -> Paris", "Hôtel Centre Paris", 3000.0);

        // Test 5 : vérifier que la réservation peut être annulée
        facade.annulerVoyage();

        // Test 2 : vol indisponible
        vol.setDisponible(false);
        hotel.setDisponible(true);
        facade.reserverVoyage("AT740 - Fès -> Paris", "Hôtel Centre Paris", 3000.0);

        // Test 3 : hôtel indisponible (vol disponible)
        vol.setDisponible(true);
        hotel.setDisponible(false);
        facade.reserverVoyage("AT740 - Fès -> Paris", "Hôtel Centre Paris", 3000.0);

        // Test 4 : paiement insuffisant (vol et hôtel disponibles)
        vol.setDisponible(true);
        hotel.setDisponible(true);
        facade.reserverVoyage("AT740 - Fès -> Paris", "Hôtel Centre Paris", 1200.0);
    }
}