// Classe Client optionnelle (présente dans le diagramme UML)
public class Client {
    private final String nom;

    public Client(String nom) {
        this.nom = nom;
    }

    public void reserverVoyage(FacadeReservation facade, String vol, String hotel, double montant) {
        System.out.println("Client : " + nom);
        facade.reserverVoyage(vol, hotel, montant);
    }
}