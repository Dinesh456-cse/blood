package com.bbms.bloodbank.controller;

import com.bbms.bloodbank.entity.Acceptor;
import com.bbms.bloodbank.service.AcceptorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/acceptors")
@CrossOrigin(origins = "*")
public class AcceptorController {
    @Autowired
    private AcceptorService acceptorService;

    // Register new acceptor
    @PostMapping("/register")
    public Acceptor register(@RequestBody Acceptor acceptor) {
        return acceptorService.registerAcceptor(acceptor);
    }

    // Login
    @PostMapping("/login")
    public Acceptor login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        return acceptorService.login(email, password);
    }


    @GetMapping
    public List<Acceptor> getAll() {
        return acceptorService.getAllAcceptors();
    }




}
