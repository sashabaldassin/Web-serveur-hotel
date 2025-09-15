package com.uca.entity;

public class PersonneEntity {
    private String nom;
    private String prenom;
    private int id;
    private String numTel;
    private String pseudo;

    public PersonneEntity(){

    }

    /**
     * Constructeur.
     * @param id Identifiant de la personne.
     * @param nom le nom.
     * @param prenom le prénom.
     * @param numTel le numéro de téléphone.
     * @param pseudo le pseudo.
     */
    public PersonneEntity(int id, String nom, String prenom, String numTel, String pseudo) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.numTel = numTel;
        this.pseudo = pseudo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom!=null ? nom : "inconnue";
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom!=null ? prenom : "inconnue";
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumTel() {
        return numTel!=null ? numTel : "0000000000";
    }

    public void setNumTel(String numTel) {
        this.numTel = numTel;
    }

    public String getPseudo() {
        return pseudo!=null ? pseudo : "inconnue";
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }
}
