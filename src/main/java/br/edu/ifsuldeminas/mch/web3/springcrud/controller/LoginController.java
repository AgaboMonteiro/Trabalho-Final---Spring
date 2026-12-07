package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")//recebe acessos à página /login.
    public String login() {
        return "login";
    }
}