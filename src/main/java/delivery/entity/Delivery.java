package delivery.entity;






import javax.persistence.*;
import java.util.Date;



import javax.persistence.*;

@Entity
@Table(name = "delivery")
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String date;   // ✅ String type (NO @Temporal)

    private String status;

    // Default Constructor
    public Delivery() {}

    // Parameterized Constructor
    public Delivery(String name, String date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}