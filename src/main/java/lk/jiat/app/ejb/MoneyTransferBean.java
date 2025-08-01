package lk.jiat.app.ejb;


import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.jiat.app.model.*;
import lk.jiat.app.exception.InsufficientBalance;

import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class MoneyTransferBean {

    @PersistenceContext
    private EntityManager em;

    public Transaction transferInternal(User user, int toAccountId, double amount)
            throws InsufficientBalance {

        Account sender = em.createQuery("SELECT a FROM Account a WHERE a.user = :user", Account.class)
                .setParameter("user", user)
                .getSingleResult();

        if (sender.getBalance() < amount) {
            throw new InsufficientBalance("Insufficient Balance in your account to proceed the payment.");
        }

        Account receiver = em.find(Account.class, toAccountId); // assumed to exist

        TransactionType debit = em.createQuery("SELECT t FROM TransactionType t WHERE t.transfer_type = 'debit'", TransactionType.class)
                .getSingleResult();

        Bank bank = em.find(Bank.class, 9); // assumed to exist

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        Transaction transaction = new Transaction();
        transaction.setTransaction(amount);
        transaction.setDateTransferred(LocalDateTime.now());
        transaction.setAccount(sender);
        transaction.setTransfer_type_id(debit);
        transaction.setBank_id(bank);

        em.merge(sender);
        em.merge(receiver);
        em.persist(transaction);

        return transaction;
    }

    public Transaction transferExternal(User user, int bankId, double amount)
            throws InsufficientBalance {

        Account sender = em.createQuery("SELECT a FROM Account a WHERE a.user = :user", Account.class)
                .setParameter("user", user)
                .getSingleResult();

        if (sender.getBalance() < amount) {
            throw new InsufficientBalance("Insufficient Balance in your account to proceed the payment.");
        }

        Bank bank = em.find(Bank.class, bankId); // assumed to exist
        TransactionType debit = em.createQuery("SELECT t FROM TransactionType t WHERE t.transfer_type = 'debit'", TransactionType.class)
                .getSingleResult();

        sender.setBalance(sender.getBalance() - amount);

        Transaction transaction = new Transaction();
        transaction.setTransaction(amount);
        transaction.setDateTransferred(LocalDateTime.now());
        transaction.setAccount(sender);
        transaction.setTransfer_type_id(debit);
        transaction.setBank_id(bank);

        em.merge(sender);
        em.persist(transaction);

        return transaction;
    }

    public List<Transaction> findAllTransactions() {
        return em.createQuery("SELECT t FROM Transaction t ORDER BY t.dateTransferred DESC", Transaction.class).getResultList();
    }

    public List<Transaction> findTransactionsByAccountId(int accountId) {
        return em.createQuery(
                        "SELECT t FROM Transaction t WHERE t.account.id = :accountId ORDER BY t.dateTransferred DESC",
                        Transaction.class)
                .setParameter("accountId", accountId)
                .getResultList();
    }
}