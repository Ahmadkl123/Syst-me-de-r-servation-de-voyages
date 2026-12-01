// 2 & 4. Service de gestion des hôtels
public class ServiceHotel {
    private boolean disponible;

    public ServiceHotel(boolean disponible) {
        this.disponible = disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean verifier() {
        System.out.println("  [ServiceHotel] Vérification de la disponibilité des hôtels... " + (disponible ? "Disponible" : "Indisponible"));
        return disponible;
    }

    public boolean reserver() {
        if (!disponible) {
            System.out.println("  [ServiceHotel] Impossible de réserver l'hôtel : non disponible.");
            return false;
        }
        System.out.println("  [ServiceHotel] Hôtel réservé avec succès.");
        return true;
    }

    public void annuler() {
        System.out.println("  [ServiceHotel] Réservation de l'hôtel annulée.");
    }
}