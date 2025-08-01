package lk.jiat.app.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "transaction_type")
public class TransactionType implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "transfer_type", nullable = false)
    private String transfer_type;

    public TransactionType() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTransfer_type() {
        return transfer_type;
    }

    public void setTransfer_type(String transfer_type) {
        this.transfer_type = transfer_type;
    }
}
