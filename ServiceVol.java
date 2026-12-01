// 1 & 4. Service de gestion des vols
public class ServiceVol {
    private boolean disponible;

    public ServiceVol(boolean disponible) {
        this.disponible = disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean verifier() {
        System.out.println("  [ServiceVol] Vérification de la disponibilité des vols... " + (disponible ? "Disponible" : "Indisponible"));
        return disponible;
    }

    public boolean reserver() {
        if (!disponible) {
            System.out.println("  [ServiceVol] Impossible de réserver le vol : non disponible.");
            return false;
        }
        System.out.println("  [ServiceVol] Vol réservé avec succès.");
        return true;
    }

    public void annuler() {
        System.out.println("  [ServiceVol] Réservation du vol annulée.");
    }
}