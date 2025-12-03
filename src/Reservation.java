import java.sql.*;

public class Reservation {
    private int id;
    private int seatNumber;
    private boolean pay;
    private Seance seance;
    private Spectateur spectateur;

    public Reservation(int seatNumber, boolean pay, Seance seance, Spectateur spectateur) {
        this.seatNumber = seatNumber;
        this.pay = pay;
        this.seance = seance;
        this.spectateur = spectateur;

        seance.addReservation(this);
        spectateur.addReservation(this);
    }

    public boolean addReservation(Connection con) {
        try {
            String sql = "INSERT INTO reservation (seatnumber, pay, seance_id, spectateur_id) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pst.setInt(1, this.seatNumber);
                pst.setBoolean(2, this.pay);
                pst.setInt(3, this.seance.getId());
                pst.setInt(4, this.spectateur.getIdSpectateur());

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isPay() {
        return pay;
    }

    public void setPay(boolean pay) {
        this.pay = pay;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }

    public Spectateur getSpectateur() {
        return spectateur;
    }

    public void setSpectateur(Spectateur spectateur) {
        this.spectateur = spectateur;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "seatNumber=" + seatNumber +
                ", pay=" + pay +
                ", seance=" + seance +
                ", spectateur=" + spectateur +
                '}';
    }
}
