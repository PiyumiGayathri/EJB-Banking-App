package lk.jiat.app.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "account_type")
public class AccountType implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "acc_type", nullable = false)
    private String accountType;

    @ManyToOne
    @JoinColumn(name = "interests_id", nullable = false)
    private InterestRate rate;

    public AccountType() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAccount_type() {
        return accountType;
    }

    public void setAccount_type(String account_type) {
        this.accountType = account_type;
    }

    public InterestRate getRate() {
        return rate;
    }

    public void setRate(InterestRate rate) {
        this.rate = rate;
    }
}
