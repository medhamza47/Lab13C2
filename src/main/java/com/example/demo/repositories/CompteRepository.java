package com.example.demo.repositories;

import com.example.demo.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    @Modifying
    @Transactional
    @Query("delete from Compte c where c.id = :id")
    int supprimerParId(@Param("id") long id);
}
