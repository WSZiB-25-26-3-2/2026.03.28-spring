package pl.edu.wszib.spring.controllers;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.edu.wszib.spring.services.INameService;

@Controller
@RequiredArgsConstructor
public class SimpleController {

    private final INameService nameService;

    @GetMapping({"/test1", "/"})
    //@RequestMapping(path = "/test1", method = RequestMethod.GET)
    public String test1(HttpSession session) {
        if(session.getAttribute("logged") != null &&
                (boolean) session.getAttribute("logged")) {
            return "index";
        }
        return "redirect:/login";
    }

    //@GetMapping(path = {"/test1", "/test2", "/test3"})
    //@GetMapping("/test1")
    @GetMapping("/test2")
    public String test2() {
        System.out.println("Cos dziala 2 !!!");
        System.out.println("Jupi 2 !!!");
        return "index";
    }

    @GetMapping("/test3")
    public String test3(Model model) {
        model.addAttribute(
                "randomName",
                this.nameService.getRandom()
        );
        model.addAttribute(
                "names",
                this.nameService.getAll()
        );
        return "names";
    }

    @GetMapping("/test4")
    public String test4(@RequestParam(value = "imie", required = false) String name,
                        @RequestParam(value = "nazwisko", required = false) String surname) {
        System.out.println("Imie: " + name);
        System.out.println("Nazwisko: " + surname);
        return "index";
    }

    @GetMapping("/test5/{imie}/{nazwisko}/{wiek}")
    public String test5(@PathVariable("imie") String imie,
                        @PathVariable("nazwisko") String nazwisko,
                        @PathVariable("wiek") int wiek) {
        System.out.println("Imie: " + imie + " Nazwisko: " + nazwisko);
        System.out.println("Wiek: " + wiek);
        return "index";
    }

    @GetMapping("/form")
    public String form() {
        return "form";
    }

    @PostMapping("/form")
    public String form2(@RequestParam("name") String name,
                        @RequestParam("surname") String surname) {
        System.out.println(name);
        System.out.println(surname);
        return "index";
    }
}
