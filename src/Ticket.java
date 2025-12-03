import java.time.LocalDateTime;

public class Ticket {

    private int numeroTicket;
    private double prix;
    private Reservation reservation;
    private LocalDateTime dateEmission;
    private String paymentMethod;
    private static int counter = 1;

    public Ticket(double prix, Reservation reservation, String paymentMethod) {
        this.prix = prix;
        this.reservation = reservation;
        this.paymentMethod = paymentMethod;
        this.dateEmission = LocalDateTime.now();
    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public double getPrix() {
        return prix;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public LocalDateTime getDateEmission() {
        return dateEmission;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void printTicket() {
        System.out.println("==========  TICKET CINÉMA  ==========");
        System.out.println("Ticket N°      : " + numeroTicket);
        System.out.println("Film           : " + reservation.getSeance().getFilm().getTitle());
        System.out.println("Catégorie      : " + reservation.getSeance().getFilm().getCategory());
        System.out.println("Durée          : " + reservation.getSeance().getFilm().getDuree() + " min");
        System.out.println("Salle          : " + reservation.getSeance().getSalle());
        System.out.println("Horaire        : " + reservation.getSeance().getHoraire());
        System.out.println("Spectateur     : " + reservation.getSpectateur().getNom());
        System.out.println("Siège          : " + reservation.getSeatNumber());
        System.out.println("Prix           : " + prix + " DH");
        System.out.println("Paiement       : " + paymentMethod);
        System.out.println("Date émission  : " + dateEmission);
        System.out.println("==========================================");
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "numeroTicket=" + numeroTicket +
                ", prix=" + prix +
                ", reservation=" + reservation +
                ", dateEmission=" + dateEmission +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}
