package com.uca.entity;


public class ImmeubleEntity {
    private String nom;
    private String adresse;
    private int id;
    private SyndicatEntity syndicat;
    private float latitude;
    private float longitude;
    private int syndic;

    /**
     * Constructeur.
     * @param nom Le nom de l'immeuble.
     * @param adresse l'adresse.
     * @param id l'identifiant.
     * @param syndic le syndicat.
     * @param latitude la latitude.
     * @param longitude la longitude.
     */
    public ImmeubleEntity(String nom, String adresse, int id, int syndic, float latitude, float longitude){
        this.nom = nom;
        this.adresse = adresse;
        this.id = id;
        this.syndic = syndic;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public ImmeubleEntity() {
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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public SyndicatEntity getSyndicat() {
        return syndicat;
    }

    public void setSyndicat(SyndicatEntity syndicat) {
        this.syndicat = syndicat;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public int getSyndic(){ return this.syndic;}
}
