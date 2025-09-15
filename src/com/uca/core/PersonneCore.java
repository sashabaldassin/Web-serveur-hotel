package com.uca.core;

import com.uca.dao.PersonneDAO;
import com.uca.entity.OccupationEntity;
import com.uca.entity.PersonneEntity;
import java.util.ArrayList;

public class PersonneCore {
    /**
     * getAllPersonnes.
     * @return la liste de toutes les personnes.
     */
    public static ArrayList<PersonneEntity> getAllPersonnes() {
        return new PersonneDAO().getAllPersonnes();
    }

    /**
     * getCompte.
     * @param personne la personne que l'on veut.
     * @return le compte de cette personne.
     */
    public static PersonneEntity getCompte(int personne) {
        return new PersonneDAO().getCompte(personne);
    }


    /**
     * modifCompte.
     * @param p les modifications apportées au compte de la personne.
     */
    public static void modifCompte(PersonneEntity p) {
        new PersonneDAO().modifCompte(p);
    }


    /**
     * modifCompte.
     * @param p les modifications apportées au compte de la personne.
     * @param mdp le nouveau mot de passe.
     */
    public static void modifCompte(PersonneEntity p, String mdp) {
        new PersonneDAO().modifCompte(p, mdp);
    }

    /**
     * add.
     * Ajoute une personne dans la base de données.
     * @param obj la personne qui va être ajoutée.
     * @param mdp son mot de passe.
     * @param occ son occupation.
     */
    public static void add(PersonneEntity obj, String mdp, OccupationEntity occ){new PersonneDAO().addPersonne(obj, mdp, occ);}

}
