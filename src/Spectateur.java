import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class Spectateur {
    private int idSpectateur;
    private String nom;
    private String email;
    private List<Reservation> reservations = new ArrayList<>();

    public Spectateur(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    public boolean addSpectateur(Connection con) {
        try {
            String sql = "INSERT INTO spectateur (nom, email) VALUES (?, ?)";
            try (PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pst.setString(1, this.nom);
                pst.setString(2, this.email);

                int rs = pst.executeUpdate();

                if (rs > 0) {
                    ResultSet generatedKeys = pst.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        this.idSpectateur = generatedKeys.getInt(1);
                    }
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
        return false;
    }

    public int getIdSpectateur() {
        return idSpectateur;
    }

    public void setIdSpectateur(int idSpectateur) {
        this.idSpectateur = idSpectateur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addReservation(Reservation reserv) {
        reservations.add(reserv);
    }

    public void afficher() {
        System.out.println("Spectateur ID: " + idSpectateur);
        System.out.println("Nom        : " + nom);
        System.out.println("Email      : " + email);
    }

    @Override
    public String toString() {
        return "Spectateur{" +
                "idSpectateur=" + idSpectateur +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
