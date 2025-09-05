package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRep;

    public void afficherPersonnes() {
        List<Person> personnes = personRep.findAll();
        personnes.forEach(System.out::println);
    }
}
