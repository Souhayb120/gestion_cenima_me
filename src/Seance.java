import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Seance {
    private int id;
    private Film film;
    private LocalTime horaire;
    private String salle;
    private int maxCapacity;
    private List<Spectateur> spectateurs = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Seance(Film film, LocalTime horaire, String salle, int maxCapacity) {
        this.film = film;
        this.horaire = horaire;
        this.salle = salle;
        this.maxCapacity = maxCapacity;
        film.addSeance(this);
    }

    public boolean addSeance(Connection con) {
        try {
            String sql = "INSERT INTO seance (salle, capacite, film_id) VALUES (?, ?, ?)";
            try (PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pst.setString(1, this.salle);
                pst.setInt(2, this.maxCapacity);

                int filmId = findFilmId(con, film.getTitle());
                if (filmId == -1) {
                    System.err.println("Film introuvable !");
                    return false;
                }
                pst.setInt(3, filmId);

                int rs = pst.executeUpdate();
                if (rs > 0) {
                    ResultSet generatedKey = pst.getGeneratedKeys();
                    if (generatedKey.next()) {
                        this.id = generatedKey.getInt(1);
                    }
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
        return false;
    }

    public int findFilmId(Connection con, String filmTitle) {
        String sql = "SELECT id FROM film WHERE titre = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, filmTitle);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return -1; // if the film not exict
    }

    public int getId() {
        return id;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public LocalTime getHoraire() {
        return horaire;
    }

    public void setHoraire(LocalTime horaire) {
        this.horaire = horaire;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public void addSpectateur(Spectateur sp) {
        if (spectateurs.size() < maxCapacity) {
            spectateurs.add(sp);
        } else {
            System.out.println("La salle est pleine !");
        }
    }

    public void addReservation(Reservation reserv) {
        reservations.add(reserv);
    }

    public void afficher() {
        System.out.println("Séance ID : " + id);
        film.afficher();
        System.out.println("Salle     : " + salle);
        System.out.println("Horaire   : " + horaire);
        System.out.println("Capacité  : " + maxCapacity);
    }

    @Override
    public String toString() {
        return "Seance{" +
                "film=" + film +
                ", horaire=" + horaire +
                ", salle='" + salle + '\'' +
                ", maxCapacity=" + maxCapacity +
                '}';
    }
}
