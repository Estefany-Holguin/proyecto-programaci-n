package com.practicas.Controller;

import com.practicas.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        // Las páginas estáticas están en /html/
        return "redirect:/html/login.html";
    }

    @PostMapping("/login")
    public String login(HttpServletRequest request,
                        @RequestParam String username,
                        @RequestParam String password) {

        if (usuarioService.login(username, password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            // redirigimos al home
            return "redirect:/home";
        } else {
            return "redirect:/html/login.html?error=true";
        }
    }

    @GetMapping("/home")
    public String home(HttpServletRequest request) {
        if (!isLogged(request)) return "redirect:/html/login.html";
        return "redirect:/html/home.html";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession s = request.getSession(false);
        if (s != null) s.invalidate();
        return "redirect:/html/login.html";
    }

    private boolean isLogged(HttpServletRequest request) {
        HttpSession s = request.getSession(false);
        return s != null && s.getAttribute("user") != null;
    }
}
