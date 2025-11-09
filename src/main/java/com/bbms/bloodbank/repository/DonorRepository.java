package com.bbms.bloodbank.repository;


import com.bbms.bloodbank.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DonorRepository extends JpaRepository<Donor,Long> {

    List<Donor> findByBloodGroupContainingIgnoreCase(String bloodGroup);
    List<Donor> findByLocationContainingIgnoreCase(String location);
    Optional<Donor> findByEmail(String email);
}
