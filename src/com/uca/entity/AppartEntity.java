package com.uca.entity;


public class AppartEntity {
    private int id;
    private int etage;
    private int numero;
    private int superficie;
    private ImmeubleEntity immeuble;
    private int accesAppart;

    /**
     * Constructeur.
     * @param id l'identifiant de l'appartement.
     * @param etage l'étage.
     * @param numero le numéro.
     * @param superficie la superficie.
     * @param immeuble l'immeuble dans lequel il se situe.
     */
    public AppartEntity(int id, int etage, int numero, int superficie, ImmeubleEntity immeuble){
        this.id = id;
        this.etage = etage;
        this.numero = numero;
        this.superficie = superficie;
        this.immeuble = immeuble;
    }

    public AppartEntity(){

    }

    public String getNom(){
        return String.format("%d %s %s", this.numero, this.immeuble.getNom(), this.immeuble.getAdresse());
    }

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public int getEtage() {return etage;}

    public void setEtage(int etage) {this.etage = etage;}

    public int getNumero() {return numero;}

    public void setNumero(int numero) {this.numero = numero;}

    public int getSuperficie() {return superficie;}

    public void setSuperficie(int superficie) {this.superficie = superficie;}

    public ImmeubleEntity getImmeuble() {return immeuble;}

    public void setImmeuble(ImmeubleEntity immeuble) {this.immeuble = immeuble;}

    public int getAccesAppart() {return accesAppart;}

    public void setAccesAppart(int acces) {this.accesAppart = acces;}
}
