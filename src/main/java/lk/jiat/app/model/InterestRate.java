package lk.jiat.app.model;


import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "interests")
public class InterestRate implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "rate", nullable = false)
    private Double rate; // ADMIN or USER

    public InterestRate() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }
}
