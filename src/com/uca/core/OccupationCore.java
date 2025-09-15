package com.uca.core;

import com.uca.dao.OccupationDAO;
import com.uca.entity.ImmeubleEntity;
import com.uca.entity.OccupationEntity;
import com.uca.entity.PersonneEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OccupationCore {


    /**
     * getAllOccupations.
     * @return toutes les occupations.
     */
    public static ArrayList<OccupationEntity> getAllOccupations() {
        return new OccupationDAO().getAllOccupations();
    }

    /**
     * getOccupations.
     * @param id l'identifiant d'un appartement.
     * @param status le statut que l'on souhaite.
     * @return la liste des personnes ayant ce statut dans l'appartement.
     */
    public static ArrayList<PersonneEntity> getOccupations(int id, int status) {return new OccupationDAO().getOccupations(id, status);}

    /**
     * delete.
     * Supprime une occupation.
     * @param occupation l'occupation à supprimer.
     * @throws SQLException en cas d'erreur de requête.
     */
    public static void delete(OccupationEntity occupation) throws SQLException {new OccupationDAO().delete(occupation);}


    public static float statistiqueG(){return new OccupationDAO().statistiqueG();}


    public static Map<String, Float> statistiqueI(List<ImmeubleEntity> immeubles){return new OccupationDAO().statistiqueI(immeubles);}

    /**
     * createOccupation.
     * @param personne la personne qui aura une occupation.
     * @param status son statut.
     * @param appartement l'appartement dans lequel il a ce statut.
     * @return la nouvelle occupation.
     */
    public static OccupationEntity createOccupation(int personne, int status, int appartement){
        OccupationEntity entity = new OccupationEntity(appartement, status, personne);
        return entity;
    }
}
