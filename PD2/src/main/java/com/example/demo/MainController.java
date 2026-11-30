package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    private final String CODE = "3913";

    @RequestMapping(value = "/abc", method = RequestMethod.GET)
    public String indexPage() {
        System.out.println("Esmu iekšā /abc");
        return "index";
    }

    @GetMapping("/hello")
    public String helloPage() {
        return "hello";
    }

    @GetMapping("/istaba")
    public String istaba() {
        return "istaba";
    }

    @GetMapping("/uzvareja")
    public String uzvareja() {
        return "uzvareja";
    }

    @PostMapping("/uzvareja")
    public String uzvareja(Model model) {
        return "uzvareja";
    }

    @PostMapping("/istaba/gulta")
    public String gulta(Model model) {
        model.addAttribute("prieksmeti", "gulta");
        model.addAttribute("apraksts", "Pirmais cipars ir 3");
        return "spelePatik";
    }




    @PostMapping("/istaba/lampa")
    public String lampa(Model model) {
        model.addAttribute("prieksmeti", "lampa");
        model.addAttribute("apraksts", "Jums nekas nav jādara!!! Otrais cipars ir 9");
        return "istaba";
    }

    @PostMapping("/istaba/televizors")
    public String televizors(Model model) {
        model.addAttribute("prieksmeti", "televizors");
        model.addAttribute("apraksts", "Trešais cipars ir 1");
        return "english";
    }

    @PostMapping("/istaba/skapis")
    public String skapis(Model model) {
        model.addAttribute("prieksmeti", "skapis");
        model.addAttribute("apraksts", "Pēdējais cipars ir 3");
        return "calculator";
    }

    @PostMapping("/istaba/durvis")
    public String durvis(@RequestParam("password") String password, Model model) {
        model.addAttribute("prieksmeti", "durvis");
        if (password.equals(CODE)) {
            model.addAttribute("apraksts", "Durvis atvērtas!");
            return "uzvareja";
        } else {
            model.addAttribute("apraksts", "Nepareizs kods");
            return "istaba";
        }
    }


    @GetMapping("/calculator")
    public String calcPage() {
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calcPage(@RequestParam("pirmaisSkaitlis") Double pirmaisSkaitlis,
                           @RequestParam("otraisSkaitlis") Double otraisSkaitlis,
                           @RequestParam("darbiba") String darbiba,
                           Model model) {//rezyltata atgriešanai atpakaļ
        System.out.println("Metods POST");
        System.out.print(pirmaisSkaitlis);
        System.out.print(darbiba);
        System.out.println(otraisSkaitlis);

        Double result = 0.0;

        switch (darbiba){
            case "/" -> {
                if (otraisSkaitlis == 0) {
                    model.addAttribute("result", "Not possible!");
                    return "calc";
                }
                result = pirmaisSkaitlis / otraisSkaitlis;
            }
            case "*" -> result = pirmaisSkaitlis * otraisSkaitlis;
            case "+" -> result = pirmaisSkaitlis + otraisSkaitlis;
            case "-" -> result = pirmaisSkaitlis - otraisSkaitlis;
            case "^" -> result = Math.pow(pirmaisSkaitlis, otraisSkaitlis);
        }

        if (result > Double.MAX_VALUE){
            model.addAttribute("result", "Too big number!");
            return "calculator";
        } else {
            model.addAttribute("result", result);
            return "calculator";
        }

    }


    @GetMapping("/spelePatik")
    public String spelePatik(Model model) {
        return "spelePatik";
    }

    @PostMapping("/spelePatik")
    public String spelePatik(@RequestParam("spelePatik")String spelePatik,
                           Model model) {
        if (spelePatik.equals("yes")){
            model.addAttribute("result", "Pieeja ir atauta");
        } else if (spelePatik.equals("no")) {
            model.addAttribute("error", "Pieeja nav atauta");
        }

        return "spelePatik";
    }

    @GetMapping("/english")
    public String english(Model model) {

        return "english";
    }

    @PostMapping("/english")
    public String english(@RequestParam("berzs") String berzs,
                          Model model) {
        if (!berzs.equalsIgnoreCase("birch")) {
            model.addAttribute("errors", "You are wrong!!!");
        } else {
            model.addAttribute("result", "That's right!");
        }
        return "english";
    }


    @GetMapping("/sakums")
    public String sakums(Model model) {
        return "sakums";
    }

    @PostMapping("/sakums")
    public String sakums1(Model model) {

        return "istaba";
    }

}