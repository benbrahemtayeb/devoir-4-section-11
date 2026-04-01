package com.tayeb.joueurs.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tayeb.joueurs.dto.JoueurDTO;
import com.tayeb.joueurs.entities.Joueur;
import com.tayeb.joueurs.service.JoueurService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class JoueurRESTController {

    @Autowired
    JoueurService joueurService;

    @RequestMapping(method = RequestMethod.GET)
    public List<JoueurDTO> getAllJoueurs() {
        return joueurService.getAllJoueurs();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public JoueurDTO getJoueurById(@PathVariable("id") Long id) {
        return joueurService.getJoueur(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public JoueurDTO createJoueur(@RequestBody JoueurDTO joueurDTO) {
        return joueurService.saveJoueur(joueurDTO);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public JoueurDTO updateJoueur(@RequestBody JoueurDTO joueurDTO) {
        return joueurService.updateJoueur(joueurDTO);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteJoueur(@PathVariable("id") Long id) {
        joueurService.deleteJoueurById(id);
    }

    @RequestMapping(value = "/joueursEquipe/{idEquipe}", method = RequestMethod.GET)
    public List<Joueur> getJoueursByEquipe(@PathVariable("idEquipe") Long id) {
        return joueurService.findByEquipeIdCat(id);
    }
}