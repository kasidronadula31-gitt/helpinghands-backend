package com.helpinghands_backendd.repository;

import com.helpinghands_backendd.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonorRepository extends JpaRepository<Donor,Long> {

    // Case-insensitive search
    List<Donor> findByBloodGroupIgnoreCase(String bloodGroup);

}