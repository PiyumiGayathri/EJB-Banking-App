package lk.jiat.app.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.jiat.app.model.Account;
import lk.jiat.app.model.Bank;
import lk.jiat.app.model.Transaction;
import lk.jiat.app.model.TransactionType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Singleton
public class DailyInterestSchedulerBean {

    @PersistenceContext
    private EntityManager em;

    @Schedule(hour = "0", minute = "0", second = "0", persistent = false)
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void applyDailyInterest() {
        List<Account> accounts = em.createQuery("SELECT a FROM Account a", Account.class).getResultList();
        TransactionType creditType = em.createQuery(
                        "SELECT t FROM TransactionType t WHERE t.transfer_type = 'credit'", TransactionType.class)
                .getSingleResult();

        // ID 9 = internal system bank
        Bank internalBank = em.find(Bank.class, 9);

        for (Account account : accounts) {
            double balance = account.getBalance();
            double rate = account.getAccount_type_id().getRate().getRate();

            double interest = (balance * rate) / 100.0;

            BigDecimal interestBigDecimal = BigDecimal.valueOf(interest).setScale(2, RoundingMode.HALF_UP);
            double interestRounded = interestBigDecimal.doubleValue();

            if (interestRounded <= 0) continue;

            // update user acount balance according to inteerest
            account.setBalance(balance + interestRounded);
            em.merge(account);

            Transaction transaction = new Transaction();
            transaction.setAccount(account);
            transaction.setTransaction(interestRounded);
            transaction.setDateTransferred(LocalDateTime.now());
            transaction.setTransfer_type_id(creditType);
            transaction.setBank_id(internalBank);

            em.persist(transaction);
        }
    }
}
