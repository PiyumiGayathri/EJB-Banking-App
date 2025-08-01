package lk.jiat.app.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.ejb.EJB;
import lk.jiat.app.ejb.UserBean;
import lk.jiat.app.model.User;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationSessionTrackingFilter implements Filter {

    @EJB
    private UserBean userBean;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        //if user successfully authenticated via JAAS & no user in session
        if (req.getUserPrincipal() != null && (session == null || session.getAttribute("user") == null)) {
            String username = req.getUserPrincipal().getName();

            User user = userBean.findByUsername(username);

            if (user != null) {
                if ("USER".equals(user.getUserType().getType())) {
                    //user account status = 2(inactive->blocked account)
                    boolean isBlocked = user.getAccounts().stream()
                            .anyMatch(acc -> acc.getStatus() == 2);

                    if (isBlocked) {
                        //logout from JAAS
                        req.logout();
                        if (session != null) session.invalidate();

                        req.setAttribute("blockedMessage", "Your account is blocked. Please contact the bank for more details.");
                        req.getRequestDispatcher("/blocked-account.jsp").forward(req, resp);
                        return;
                    }
                }

                // user account status = 1 (active)
                session = req.getSession(true);
                session.setAttribute("user", user);
            }
        }

        chain.doFilter(request, response);
    }
}