package com.uca.dao;

import com.uca.entity.OccupationEntity;
import com.uca.entity.PersonneEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.Objects;

public class PersonneDAO extends _Generic<PersonneEntity> {

    /**
     * getAllPersonnes.
     * @return La liste de toutes les personnes.
     */
    public ArrayList<PersonneEntity> getAllPersonnes() {
        ArrayList<PersonneEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect
                    .prepareStatement("SELECT * FROM Personne WHERE nom!='inconnue' ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                PersonneEntity entity = new PersonneEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setPrenom(resultSet.getString("prenom"));
                entity.setNumTel("+33" + resultSet.getString("numTel"));
                entity.setPseudo(resultSet.getString("pseudo"));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    /**
     * getCompte.
     * @param Personne la personne.
     * @return Toutes les informations d'une personne.
     */
    public PersonneEntity getCompte(int Personne) {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Personne WHERE id=?;");
            preparedStatement.setInt(1, Personne);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                PersonneEntity entity = new PersonneEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setPrenom(resultSet.getString("prenom"));
                entity.setNumTel("+33" + resultSet.getString("numTel"));
                entity.setPseudo(resultSet.getString("pseudo"));

                return entity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * modifCompte.
     * Modifie les informations du compte d'une personne sans nouveau mot de passe.
     * @param p les nouvelles données du compte.
     */
    public void modifCompte(PersonneEntity p){
        try {
            int nb = 0;
            boolean c = true;
            if (Objects.equals(p.getPseudo(), "inconnue")) {
                while (c) {
                    PreparedStatement statement = this.connect.prepareStatement("SELECT * FROM PERSONNE WHERE pseudo=?;");
                    statement.setString(1, p.getPseudo());
                    ResultSet rs = statement.executeQuery();
                    if (rs.next()) {
                        nb++;
                        p.setPseudo("inconnue" + nb);
                    } else {
                        c = false;
                    }
                }
            }


            PreparedStatement preparedStatement = this.connect.prepareStatement("UPDATE PERSONNE SET nom = ?, prenom = ?, pseudo = ?, numTel = ? WHERE id = ?;");
            preparedStatement.setString(1, p.getNom());
            preparedStatement.setString(2, p.getPrenom());
            preparedStatement.setString(3, p.getPseudo());
            preparedStatement.setString(4, p.getNumTel());
            preparedStatement.setInt(5, p.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    /**
     * modifCompte.
     * Modifie les informations du compte d'une personne avec nouveau mot de passe.
     * @param p les nouvelles données du compte.
     */
    public void modifCompte(PersonneEntity p, String mdp){
        try {
            int nb = 0;
            boolean c = true;
            if (Objects.equals(p.getPseudo(), "inconnue")) {
                while (c) {
                    PreparedStatement statement = this.connect.prepareStatement("SELECT * FROM PERSONNE WHERE pseudo=?;");
                    statement.setString(1, p.getPseudo());
                    ResultSet rs = statement.executeQuery();
                    if (rs.next()) {
                        nb++;
                        p.setPseudo("inconnue" + nb);
                    } else {
                        c = false;
                    }
                }
            }


            PreparedStatement preparedStatement = this.connect.prepareStatement("UPDATE PERSONNE SET nom = ?, prenom = ?, pseudo = ?, numTel = ?, mdp = ? WHERE id = ?;");
            preparedStatement.setString(1, p.getNom());
            preparedStatement.setString(2, p.getPrenom());
            preparedStatement.setString(3, p.getPseudo());
            preparedStatement.setString(4, p.getNumTel());
            preparedStatement.setString(5, mdp);
            preparedStatement.setInt(6, p.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * addPersonne.
     * Ajout d'une personne dans la base de données.
     * @param obj la nouvelle personne.
     * @param mdp son mot de passe.
     * @param occ son occupation.
     */
     public void addPersonne(PersonneEntity obj, String mdp, OccupationEntity occ) {
         int next = 0;
         try {
             ResultSet rs = this.connect.prepareStatement("SELECT MAX(id) as id FROM Personne;").executeQuery();

             if (rs.next()) {
                 next = rs.getInt("id") + 1;
             }

             //On l'ajoute à la base de données
             PreparedStatement preparedStatement = this.connect.prepareStatement("INSERT INTO Personne(id, nom, prenom, numtel, pseudo, mdp) VALUES (?, ?, ?, ?, ?, ?);");
             preparedStatement.setInt(1, next);
             preparedStatement.setString(2, obj.getNom());
             preparedStatement.setString(3, obj.getPrenom());
             preparedStatement.setString(4, obj.getNumTel());
             preparedStatement.setString(5, obj.getPseudo());
             preparedStatement.setString(6, _Hash.sha256(mdp));
             preparedStatement.executeUpdate();

             //On ajoute son statut
             preparedStatement = this.connect.prepareStatement("INSERT INTO Occupation VALUES (?, ?, ?);");
             preparedStatement.setInt(1, next);
             preparedStatement.setInt(2, occ.getStatus());
             preparedStatement.setInt(3, occ.getAppartement());
             preparedStatement.executeUpdate();
         }catch (SQLException e){
             e.printStackTrace();
         }
     }

    @Override
    public PersonneEntity create(PersonneEntity obj) {
        // TODO !
        return null;
    }

    @Override
    public void delete(PersonneEntity obj) {
        // TODO !
    }
}
