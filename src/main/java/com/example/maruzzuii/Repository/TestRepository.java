package com.example.maruzzuii.Repository;

import com.example.maruzzuii.dto2.Creazione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepository extends JpaRepository<Creazione,Long>{



}
