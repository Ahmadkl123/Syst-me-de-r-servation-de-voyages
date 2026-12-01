// 3 & 4. Service de paiement
public class ServicePaiement {
    private double montant;
    private double montantMinimumRequis;

    public ServicePaiement(double montantMinimumRequis) {
        if (Double.isNaN(montantMinimumRequis) || Double.isInfinite(montantMinimumRequis) || montantMinimumRequis < 0) {
            throw new IllegalArgumentException("Le montant minimum requis doit être positif.");
        }
        this.montantMinimumRequis = montantMinimumRequis;
    }

    public void setMontantMinimumRequis(double montantMinimumRequis) {
        if (Double.isNaN(montantMinimumRequis) || Double.isInfinite(montantMinimumRequis) || montantMinimumRequis < 0) {
            throw new IllegalArgumentException("Le montant minimum requis doit être positif.");
        }
        this.montantMinimumRequis = montantMinimumRequis;
    }

    public boolean payer(double m) {
        if (Double.isNaN(m) || Double.isInfinite(m) || m < 0) {
            System.out.println("  [ServicePaiement] Paiement refusé : montant invalide.");
            return false;
        }
        if (m < montantMinimumRequis) {
            System.out.println("  [ServicePaiement] Paiement refusé : " + m + " DH est insuffisant (requis : " + montantMinimumRequis + " DH).");
            return false;
        }
        this.montant = m;
        System.out.println("  [ServicePaiement] Paiement de " + m + " DH validé.");
        return true;
    }

    public void rembourser() {
        if (montant > 0) {
            System.out.println("  [ServicePaiement] Remboursement de " + montant + " DH effectué.");
            montant = 0;
        } else {
            System.out.println("  [ServicePaiement] Aucun montant à rembourser.");
        }
    }
}