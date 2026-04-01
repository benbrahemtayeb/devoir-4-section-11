package com.tayeb.joueurs.service;

import java.util.List;
import org.springframework.data.domain.Page;

import com.tayeb.joueurs.dto.JoueurDTO;
import com.tayeb.joueurs.entities.Equipe;
import com.tayeb.joueurs.entities.Joueur;

public interface JoueurService {
	JoueurDTO saveJoueur(JoueurDTO p);
	JoueurDTO updateJoueur(JoueurDTO p);
	JoueurDTO getJoueur(Long id);
	List<JoueurDTO> getAllJoueurs();
    void deleteJoueur(Joueur p);
    void deleteJoueurById(Long id);
    Page<Joueur> getAllJoueursParPage(int page, int size);
    List<Joueur> findByNomJoueur(String nom);
    List<Joueur> findByNomJoueurContains(String nom);
    List<Joueur> findByNomPrix (String nom, Double prix);
    List<Joueur> findByEquipe (Equipe equipe);
    List<Joueur> findByEquipeIdCat(Long id);
    List<Joueur> findByOrderByNomJoueurAsc();
    List<Joueur> trierJoueursNomsPrix();
    List<Equipe> getAllEquipes();
    JoueurDTO convertEntityToDto(Joueur joueur);
    Joueur convertDtoToEntity(JoueurDTO joueurDto);
}