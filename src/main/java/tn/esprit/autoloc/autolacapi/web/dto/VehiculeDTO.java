
package tn.esprit.autoloc.autolacapi.web.dto;

import tn.esprit.autoloc.autolacapi.domain.CategorieVehicule;

import java.math.BigDecimal;

public class VehiculeDTO {

    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private String nomAgence;

    // Getters
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public CategorieVehicule getCategorie() {
        return categorie;
    }

    public BigDecimal getTarifJournalier() {
        return tarifJournalier;
    }

    public String getNomAgence() {
        return nomAgence;
    }

    // Setters
    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setCategorie(CategorieVehicule categorie) {
        this.categorie = categorie;
    }

    public void setTarifJournalier(BigDecimal tarifJournalier) {
        this.tarifJournalier = tarifJournalier;
    }

    public void setNomAgence(String nomAgence) {
        this.nomAgence = nomAgence;
    }
}
