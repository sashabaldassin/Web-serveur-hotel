package com.uca.core;

import com.uca.dao.SyndicatDAO;
import com.uca.entity.SyndicatEntity;

import java.sql.SQLException;
import java.util.ArrayList;

public class SyndicatCore {

    /**
     * getAllSyndicats.
     * @return la liste de tous les syndicats.
     */
    public static ArrayList<SyndicatEntity> getAllSyndicats() {
        return new SyndicatDAO().getAllSyndicats();
    }

    /**
     * getSyndicat.
     * @param id l'identifiant du syndicat.
     * @return les informations d'un syndicat.
     */
    public static SyndicatEntity getSyndicat(int id) {return new SyndicatDAO().getSyndicat(id);}

    /**
     * add.
     * Ajoute un syndicat.
     * @param nom le nom du syndicat.
     * @param adresse l'adresse mail du syndicat.
     * @param num le numéro de téléphone du syndicat.
     * @param referent le référent du syndicat.
     */
    public static void add(String nom, String adresse, int num, String referent) {
        new SyndicatDAO().add(nom, adresse, num, referent);
    }

    /**
     * delete.
     * Supprime un syndicat.
     * @param id l'identifiant du syndicat.
     * @throws SQLException en cas d'erreur de requête.
     */
    public static void delete(int id) throws SQLException {
        new SyndicatDAO().delete(id);
    }

    /**modifSyndicat
     * Modifie un syndicat.
     * @param s l'entité du syndicat.
     */
    public static void modifSyndicat(SyndicatEntity s){new SyndicatDAO().modifSyndicat(s);
    }


}
