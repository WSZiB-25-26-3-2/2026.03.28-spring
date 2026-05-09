package pl.edu.wszib.spring.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginForm() {
        return "form";
    }

    @PostMapping("/login")
    public String login(@RequestParam("name") String name,
                        @RequestParam("surname") String surname,
                        HttpSession session) {
        if(name.equals("admin") && surname.equals("admin")){
            session.setAttribute("logged", true);
            session.setAttribute("login", "admin");
            return "redirect:/";
        }
        else {
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("logged");
        return "redirect:/login";
    }
}
