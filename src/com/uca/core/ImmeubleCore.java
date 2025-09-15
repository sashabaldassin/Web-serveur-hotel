package com.uca.core;

import com.uca.dao.ImmeubleDAO;
import com.uca.entity.ImmeubleEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ImmeubleCore {
    /**
     * getAllImmeubles.
     * @return la liste de tous les immeubles.
     */
    public static List<ImmeubleEntity> getAllImmeubles() {return new ImmeubleDAO().getAllImmeubles();}

    /**
     * getPersonneImmeubles.
     * @param personne l'identifiant de la personne.
     * @param status le statut de la personne.
     * @return les personnes étant dans un immeuble/
     */
    public static ArrayList<ImmeubleEntity> getPersonneImmeubles(int personne, int status) {return new ImmeubleDAO().getPersonneImmeubles(personne, status);}


    /**
     * getDetailImmeuble/
     * @param id l'identifiant de l'immeuble.
     * @return les détails d'un immeuble.
     */
    public static ImmeubleEntity getDetailImmeuble(int id) {return new ImmeubleDAO().getDetailImmeuble(id);}

    /**
     * delete.
     * Supprime un immeuble.
     * @param id l'identifiant de l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public static void delete(int id) throws SQLException {
        new ImmeubleDAO().delete(id);
    }

    /**
     * hasAcces.
     * @param idImmeuble l'identifiant de l'immeuble.
     * @param idUser l'identifiant de l'utilisateur.
     * @return l'accès d'une personne par rapport à un immeuble.
     */
    public static boolean hasAcces(int idImmeuble, int idUser){
        for (ImmeubleEntity im : getPersonneImmeubles(idUser, 0)){
            if (im.getId() == idImmeuble){
                return true;
            }
        }
        for (ImmeubleEntity im : getPersonneImmeubles(idUser, 1)){
            if (im.getId() == idImmeuble){
                return true;
            }
        }
        return false;
    }

    /**
     * add.
     * Ajoute un immeuble à la base de données.
     * @param nom le nom.
     * @param adresse l'adresse.
     * @param syndicat le syndicat (identifiant).
     * @param latitude la latitude.
     * @param longitude la longitude.
     * @param etage l'étage.
     * @param numero le numéro.
     * @param superficie la superficie.
     */
    public static void add(String nom, String adresse, int syndicat, int latitude, int longitude, int etage, int numero, int superficie) {
        new ImmeubleDAO().add(nom, adresse, syndicat, latitude, longitude, etage, numero, superficie);
    }

    /**
     * modif.
     * Modifie un immeuble.
     * @param immeuble l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public static void modif(ImmeubleEntity immeuble) throws SQLException { new ImmeubleDAO().modif(immeuble);}
}
