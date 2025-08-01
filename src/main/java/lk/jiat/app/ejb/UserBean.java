package lk.jiat.app.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lk.jiat.app.model.Account;
import lk.jiat.app.model.AccountType;
import lk.jiat.app.model.User;
import lk.jiat.app.model.UserType;
import lk.jiat.app.security.PasswordEncryptor;

import java.util.List;

@Stateless
public class UserBean {

    @PersistenceContext
    private EntityManager em;

    public boolean createUser(String username, String password, String nic, String fname, String lname, String email, String mobile, String role, String accountTypeName) {
        try {
            // get user type by role
            UserType userType = em.createQuery("SELECT ut FROM UserType ut WHERE ut.type = :type", UserType.class)
                    .setParameter("type", role)
                    .getSingleResult();

            //encrypt the password
            String hashedPassword = PasswordEncryptor.encrypt(password);

            // create and persistew User (ADMIN and USER)
            User user = new User();
            user.setUsername(username);
            user.setPassword(hashedPassword);
            user.setNic(nic);
            user.setFname(fname);
            user.setLname(lname);
            user.setEmail(email);
            user.setMobile(mobile);
            user.setUserType(userType);

            em.persist(user);
            // assign user ID
            em.flush();

            // create account if user is not ADMIN
            if (!"ADMIN".equalsIgnoreCase(role)) {
                AccountType accountType = em.createQuery("SELECT at FROM AccountType at WHERE at.accountType = :type", AccountType.class)
                        .setParameter("type", accountTypeName)
                        .getSingleResult();

                Account account = new Account();
                account.setBalance(0.0);
                account.setUser(user);
                account.setAccount_type_id(accountType);

                em.persist(account);
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public void updateUser(User user) {
        // updates existing user
        em.merge(user);
    }


    public User findByUsername(String username) {
        TypedQuery<User> query = em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class);
        query.setParameter("username", username);
        return query.getResultStream().findFirst().orElse(null);
    }

    public List<User> getAllUsersByRole(String role) {
        return em.createQuery("SELECT u FROM User u WHERE u.userType.type = :role", User.class)
                .setParameter("role", role)
                .getResultList();
    }
}
