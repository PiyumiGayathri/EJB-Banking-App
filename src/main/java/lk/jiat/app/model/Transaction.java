package lk.jiat.app.model;


import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "transaction", nullable = false)
    private double transaction;

    @Column(name = "date_transferred", nullable = false)
    private LocalDateTime dateTransferred;

    @ManyToOne
    @JoinColumn(name = "accounts_id", nullable = false)
    private Account account;

    @ManyToOne
    @JoinColumn(name = "transaction_type_id", nullable = false)
    private TransactionType transfer_type_id;

    @ManyToOne
    @JoinColumn(name = "bank_id", nullable = false)
    private Bank bank_id;

    public Transaction() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTransaction() {
        return transaction;
    }

    public void setTransaction(double transaction) {
        this.transaction = transaction;
    }

    public LocalDateTime getDateTransferred() {
        return dateTransferred;
    }

    public void setDateTransferred(LocalDateTime dateTransferred) {
        this.dateTransferred = dateTransferred;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public TransactionType getTransfer_type_id() {
        return transfer_type_id;
    }

    public void setTransfer_type_id(TransactionType transfer_type_id) {
        this.transfer_type_id = transfer_type_id;
    }

    public Bank getBank_id() {
        return bank_id;
    }

    public void setBank_id(Bank bank_id) {
        this.bank_id = bank_id;
    }
}

