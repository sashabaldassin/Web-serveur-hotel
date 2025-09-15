package com.uca.entity;

public class OccupationEntity {
    private int personne;
    private int status;
    private int appartement;

    /**
     * Constructeur.
     * @param appartement l'appartement.
     * @param statut le statut.
     * @param personne la personne.
     */
    public OccupationEntity(int appartement, int statut, int personne) {
        this.personne = personne;
        this.status = statut;
        this.appartement = appartement;
    }

    public int getAppartement() {
        return appartement;
    }

    public void setAppartement(int appartement) {
        this.appartement = appartement;
    }

    public int getPersonne() {
        return personne;
    }

    public void setPersonne(int personne) {
        this.personne = personne;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

}
