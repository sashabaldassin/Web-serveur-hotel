package com.uca.entity;


public class SyndicatEntity {
    private String nom;
    private String adresseMail;
    private int id;
    private PersonneEntity referent;
    private String numTel;
    private int ref; //Seul un entier sert dans certain cas, c'est plus rapide.


    /**
     * Constructeur.
     * @param id identifiant du syndicat.
     * @param nom le nom.
     * @param num le numéro de téléphone.
     * @param adresseMail l'adresse mail.
     * @param referent le référent.
     */
    public SyndicatEntity(int id, String nom, String num, String adresseMail, int referent){
        this.nom = nom;
        this.adresseMail = adresseMail;
        this.id = id;
        this.ref = referent;
        this.numTel = num;

    }


    public SyndicatEntity() {
        //Ignored !
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresseMail() {
        return adresseMail;
    }

    public void setAdresseMail(String adresseMail) {
        this.adresseMail = adresseMail;
    }

    public String getNumTel(){return numTel;}

    public void setNumTel(String numTel) {this.numTel = numTel;}

    public PersonneEntity getReferent(){return referent;}

    public int getRef(){return this.ref;}

    public void setReferent(PersonneEntity referent){this.referent = referent;}
}
