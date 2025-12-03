import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Film {
    private int id;
    private String title;
    private String category;
    private double duree;
    private List<Seance> seances;

    public Film(String title, String category, double duree) {
        this.title = title;
        this.category = category;
        this.duree = duree;
        this.seances = new ArrayList<>();
    }

    public boolean addFilm(Connection con) {
        try {
            String sql = "INSERT INTO film (titre, categorie, duree) VALUES (?, ?, ?)";
            try (PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pst.setString(1, this.title);
                pst.setString(2, this.category);
                pst.setDouble(3, this.duree);

                int rs = pst.executeUpdate();
                if (rs > 0) {
                    ResultSet generatKey = pst.getGeneratedKeys();
                    if (generatKey.next()) {
                        this.id = generatKey.getInt(1);
                    }
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDuree() {
        return duree;
    }

    public void setDuree(double duree) {
        this.duree = duree;
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }

    public void addSeance(Seance s) {
        seances.add(s);
    }

    public void afficher() {
        System.out.println("Film ID   : " + id);
        System.out.println("Titre     : " + title);
        System.out.println("Catégorie : " + category);
        System.out.println("Durée     : " + duree + " min");
    }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", duree=" + duree +
                '}';
    }
}
