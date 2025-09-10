package todoapp.entity;


import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="tasks")
public class Task implements Serializable {


    @Id // 3. Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. Tells the DB to auto-generate this ID
    private Long id;

    @Column(nullable = false) // 5. Maps this field to a column
    private String title;

    @Column(name = "completed")
    private boolean isCompleted;

    @ManyToOne(fetch = FetchType.LAZY,cascade = {CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "user_id")
    private User owner;



    // A no-argument constructor is required by JPA
    public Task() {
    }

    // Our original constructor
    public Task(String title) {
        this.title = title;
        this.isCompleted = false;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}