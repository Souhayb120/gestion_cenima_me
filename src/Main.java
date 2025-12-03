import java.sql.*;
import java.time.LocalTime;

public class Main {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/gestion_cenima";
    static final String USER = "postgres";
    static final String PASS = "sami120@";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            // Create a Spectateur
            Spectateur spectateur = new Spectateur("souhayb", "souhayb@example.com");
            if (spectateur.addSpectateur(conn)) {
                System.out.println("Spectateur added successfully!");
                spectateur.afficher();
            }

            // Create a Film
            Film film = new Film("Game of Thrones", "Action", 60);
            if (film.addFilm(conn)) {
                System.out.println("Film added successfully!");
                film.afficher();
            }

            // Create a Seance
            Seance seance = new Seance(film, LocalTime.of(18, 30), "Salle 1", 50);
            if (seance.addSeance(conn)) {
                System.out.println("Seance added successfully!");
                seance.afficher();
            }

            // Create a Reservation
            Reservation reservation = new Reservation(10, true, seance, spectateur);
            if (reservation.addReservation(conn)) {
                System.out.println("Reservation added successfully!");
                System.out.println(reservation);
            }

            // Create a Ticket
            Ticket ticket = new Ticket(120.0, reservation, "Cash");
            ticket.printTicket();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
