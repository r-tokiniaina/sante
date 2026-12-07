package app.medicall.controller;

import app.medicall.entity.Utilisateur;
import app.medicall.exception.AppException;
import app.medicall.service.UtilisateurService;
import dev.tkspring.ModelAndView;
import dev.tkspring.Session;
import dev.tkspring.annotation.Controller;
import dev.tkspring.annotation.Url;
import dev.tkspring.constant.HttpMethod;
import java.util.Optional;

@Controller
public class AuthController {

    @Url("/")
    public ModelAndView login() {
        return new ModelAndView("auth/login");
    }

    @Url(method = HttpMethod.POST, value = "/")
    public ModelAndView postLogin(String login, String motDePasse, Session session) {
        ModelAndView mav;
        try {
            Optional<Utilisateur> u = UtilisateurService.findByLoginEtMotDePasse(login, motDePasse);
            if (u.isEmpty()) {
                throw new AppException("Login ou mot de passe incorrect");
            }
            else {
                session.set("user", u.get());
                session.set("userRole", u.get().getRole().getCode());

                mav = new ModelAndView("action");
                mav.set("redirection", "/patients");
            }
        }
        catch (AppException e) {
            mav = login();
            mav.set("error", e);
        }
        return mav;
    }

    @Url("/sans-login")
    public ModelAndView sansLogin(Session session) {
        session.set("user", null);
        session.set("userRole", null);

        ModelAndView mav = new ModelAndView("action");
        mav.set("redirection", "/patients");
        return mav;
    }

    @Url("/logout")
    public ModelAndView logout(Session session) {
        session.remove("user");
        session.remove("userRole");

        ModelAndView mav = new ModelAndView("action");
        mav.set("redirection", "/");
        return mav;
    }
}
