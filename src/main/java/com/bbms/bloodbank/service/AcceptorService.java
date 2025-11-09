package com.bbms.bloodbank.service;


import com.bbms.bloodbank.entity.Acceptor;
import com.bbms.bloodbank.repository.AcceptorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcceptorService {
    @Autowired
    private AcceptorRepository acceptorRepository;

    // ✅ Register new acceptor
    public Acceptor registerAcceptor(Acceptor acceptor) {
        return acceptorRepository.save(acceptor);
    }

    // ✅ Login
    public Acceptor login(String email, String password) {
        Acceptor acceptor = acceptorRepository.findByEmail(email);
        if (acceptor != null && acceptor.getPassword().equals(password)) {
            return acceptor;
        }
        return null;
    }

    // ✅ Get all acceptors
    public List<Acceptor> getAllAcceptors() {
        return acceptorRepository.findAll();
    }

}
