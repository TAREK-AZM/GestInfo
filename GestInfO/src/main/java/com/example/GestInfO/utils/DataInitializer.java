package com.example.GestInfO.utils;

import com.example.GestInfO.dao.CoursRepository;
import com.example.GestInfO.dao.FiliereRepository;
import com.example.GestInfO.entity.Cours;
import com.example.GestInfO.entity.Filiere;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(FiliereRepository filiereRepository, CoursRepository coursRepository) {
        return args -> {
            if (filiereRepository.count() == 0) {
                Filiere info = Filiere.builder().code("INFO").nom("Informatique").build();
                Filiere gind = Filiere.builder().code("GIND").nom("Génie Industriel").build();
                
                filiereRepository.save(info);
                filiereRepository.save(gind);

                Cours java = Cours.builder().code("JAVA01").intitule("Programmation Java").filieres(Set.of(info)).build();
                Cours sql = Cours.builder().code("SQL02").intitule("Bases de Données").filieres(Set.of(info, gind)).build();
                Cours log = Cours.builder().code("LOG03").intitule("Logistique").filieres(Set.of(gind)).build();

                coursRepository.save(java);
                coursRepository.save(sql);
                coursRepository.save(log);
            }
        };
    }
}
