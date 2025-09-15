package com.uca.core;

import com.uca.dao.AppartDAO;
import com.uca.entity.AppartEntity;

import java.sql.SQLException;
import java.util.ArrayList;

public class AppartCore {
    /**
     * getAllApparts.
     * @return la liste de tous les appartements.
     */
    public static ArrayList<AppartEntity> getAllApparts() {
        return new AppartDAO().getAllApparts();
    }

    /**
     * getAppart.
     * @param id L'identifiant de l'appartement.
     * @return un appartement.
     */
    public static AppartEntity getAppart(int id) {return new AppartDAO().getAppart(id);}

    /**
     * getListeAppart.
     * @param id l'identifiant de l'immeuble.
     * @return tous les appartements d'un immeuble.
     */
    public static ArrayList<AppartEntity> getListeAppart(int id) {return new AppartDAO().getImmeublesAppart(id);}

    /**
     * getListeAppart.
     * @param id l'identifiant de l'immeuble.
     * @param personne l'identifiant d'une personne.
     * @return tous les appartements de l'immeuble auxquels l'utilisateur a accès.
     */
    public static ArrayList<AppartEntity> getListeAppart(int id, int personne) {return new AppartDAO().getImmeublesAppart(id, personne);}

    /**
     * delete.
     * Supprime un appartement.
     * @param id l'identifiant de l'appartement.
     * @throws SQLException en cas d'erreur de requête.
     */
    public static void delete(int id) throws SQLException {
        new AppartDAO().deleteAppart(id);
    }

    /**
     * acces.
     * @param id l'id de l'immeuble.
     * @param personne l'id de la personne.
     * @return l'accès d'un utilisateur sur un appartement.
     */
    public static boolean acces(int id, int personne) {return AppartDAO.getAcces(id, personne);}

    /**
     * add.
     * @param id l'identifiant de l'immeuble.
     * @param etage l'étage.
     * @param numero le numéro.
     * @param superficie la superficie.
     */
    public static void add(int id, int etage, int numero, int superficie){ new AppartDAO().add(id, etage, numero, superficie);}

    /**
     * modif.
     * Modifie les données d'un immeuble.
     * @param a l'immeuble.
     */
    public static void modif(AppartEntity a){ new AppartDAO().modif(a);}

}
