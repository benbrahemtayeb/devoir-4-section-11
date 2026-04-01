package com.tayeb.joueurs;

import java.util.Date;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.tayeb.joueurs.entities.Joueur;


@SpringBootApplication
public class Joueurs2Application implements CommandLineRunner {

	@Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
	
    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(Joueurs2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
    	repositoryRestConfiguration.exposeIdsFor(Joueur.class);
        /*joueurService.saveJoueur(new Joueur("Cristiano Ronaldo", 200000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Messi", 180000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Neymar", 150000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Mbappe", 220000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Benzema", 130000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Salah", 160000.0, new Date()));*/
    }
    
}