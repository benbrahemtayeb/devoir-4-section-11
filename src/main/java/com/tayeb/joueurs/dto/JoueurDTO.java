package com.tayeb.joueurs.dto;

import java.util.Date;
import com.tayeb.joueurs.entities.Equipe;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoueurDTO {
    private Long idJoueur;
    private String nomJoueur;
    private Double prixJoueur;
    private Date dateTransfert;
    private Equipe equipe;
}