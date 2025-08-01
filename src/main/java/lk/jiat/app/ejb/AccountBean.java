package lk.jiat.app.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.jiat.app.model.Account;

@Stateless
public class AccountBean {

    @PersistenceContext
    private EntityManager em;

    public void updateAccountStatus(int accountId, int status) {
        Account account = em.find(Account.class, accountId);
        if (account != null) {
            account.setStatus(status);
        }
    }
}