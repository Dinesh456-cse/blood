package com.bbms.bloodbank.repository;


import com.bbms.bloodbank.entity.Acceptor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcceptorRepository extends JpaRepository<Acceptor, Long> {
    Acceptor findByEmail(String email);

}
