public class FacadeReservation {
    private final ServiceVol serviceVol;
    private final ServiceHotel serviceHotel;
    private final ServicePaiement servicePaiement;
    private boolean reservationConfirmee;

    public FacadeReservation(ServiceVol serviceVol, ServiceHotel serviceHotel, ServicePaiement servicePaiement) {
        if (serviceVol == null || serviceHotel == null || servicePaiement == null) {
            throw new IllegalArgumentException("Les services de réservation ne peuvent pas être null.");
        }
        this.serviceVol = serviceVol;
        this.serviceHotel = serviceHotel;
        this.servicePaiement = servicePaiement;
    }

    public boolean reserverVoyage(String vol, String hotel, double montant) {
        System.out.println("\n[FacadeReservation] Début de la réservation...");

        if (reservationConfirmee) {
            System.out.println("[FacadeReservation] Une réservation est déjà active. Annulez-la avant d'en créer une nouvelle.");
            return false;
        }

        if (!serviceVol.verifier()) {
            System.out.println("[FacadeReservation] Réservation impossible : vol indisponible.");
            return false;
        }

        if (!serviceHotel.verifier()) {
            System.out.println("[FacadeReservation] Réservation impossible : hôtel indisponible.");
            return false;
        }

        if (!servicePaiement.payer(montant)) {
            System.out.println("[FacadeReservation] Réservation impossible : paiement refusé.");
            return false;
        }

        if (!serviceVol.reserver()) {
            servicePaiement.rembourser();
            System.out.println("[FacadeReservation] Réservation impossible : le vol n'a pas pu être réservé.");
            return false;
        }

        if (!serviceHotel.reserver()) {
            serviceVol.annuler();
            servicePaiement.rembourser();
            System.out.println("[FacadeReservation] Réservation impossible : l'hôtel n'a pas pu être réservé.");
            return false;
        }

        reservationConfirmee = true;
        System.out.println("[FacadeReservation] Réservation confirmée : " + vol + " / " + hotel);
        return true;
    }

    public boolean annulerVoyage() {
        if (!reservationConfirmee) {
            System.out.println("[FacadeReservation] Aucune réservation active à annuler.");
            return false;
        }

        serviceVol.annuler();
        serviceHotel.annuler();
        servicePaiement.rembourser();
        reservationConfirmee = false;
        System.out.println("[FacadeReservation] Réservation annulée.");
        return true;
    }
}
