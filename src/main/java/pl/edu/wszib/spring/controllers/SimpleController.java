package pl.edu.wszib.spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class SimpleController {

    @GetMapping("/test1")
    //@RequestMapping(path = "/test1", method = RequestMethod.GET)
    public String test1() {
        System.out.println("Cos dziala !!!");
        System.out.println("Jupi !!!");
        return "kjsdfgjkhdjkfg";
    }

    //@GetMapping(path = {"/test1", "/test2", "/test3"})
    //@GetMapping("/test1")
    @GetMapping("/test2")
    public String test2() {
        System.out.println("Cos dziala 2 !!!");
        System.out.println("Jupi 2 !!!");
        return "kjsdfgjkhdjkfg";
    }
}
