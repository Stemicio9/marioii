package com.example.maruzzuii.testController2;

import com.example.maruzzuii.Repository.TestRepository;
import com.example.maruzzuii.dto2.Creazione;
import com.example.maruzzuii.testServices2.TestServicesII;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestControllerII {

    private final TestServicesII test;
    @Autowired
    public TestControllerII( TestServicesII nuovo){
        this.test = nuovo;
    }

    @GetMapping("/prova")
    public String inizializzazione ()
    {
        return "new creazione()";
    }

    @PostMapping ("/prova")
    public Creazione iniz (@RequestBody Creazione x)
    {
        Creazione nuw = new Creazione(x.getValore());

        return nuw;

    }
    @PutMapping ("/prova")
    public Creazione edit (@RequestBody Creazione x)
    {
        Creazione ed = test.rework(x);

        return ed;

    }

    @DeleteMapping ("/prova")
    public void delete (@RequestBody Creazione x){

        test.eliminare(x);


    }

}
