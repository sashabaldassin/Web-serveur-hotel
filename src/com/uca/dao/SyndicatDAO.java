package com.uca.dao;

import com.uca.core.PersonneCore;
import com.uca.entity.SyndicatEntity;

import java.sql.*;
import java.util.ArrayList;


public class SyndicatDAO extends _Generic<SyndicatEntity>  {

    /**
     * getAllSyndicats.
     * @return la liste de tous les syndicats.
     */
    public ArrayList<SyndicatEntity> getAllSyndicats() {
        ArrayList<SyndicatEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Syndicat ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                SyndicatEntity entity = new SyndicatEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setAdresseMail(resultSet.getString("adresseMail"));
                entity.setNumTel("+33" + resultSet.getString("numTel"));
                entity.setReferent(PersonneCore.getCompte(resultSet.getInt("referent")));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    /**
     * getSyndicat.
     * @param id l'identifiant du syndicat.
     * @return les informations d'un syndicat.
     */
    public SyndicatEntity getSyndicat(int id) {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Syndicat WHERE id=?;");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                SyndicatEntity entity = new SyndicatEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setAdresseMail(resultSet.getString("adresseMail"));
                entity.setNumTel("+33" + resultSet.getString("numTel"));
                entity.setReferent(PersonneCore.getAllPersonnes().get(resultSet.getInt("referent")));

                return entity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * add.
     * Ajout d'un syndicat à la base de données.
     * @param nom le nom du syndicat.
     * @param adresse l'adresse.
     * @param numero le numéro.
     * @param referent le référent.
     */
    public void add(String nom, String adresse, int numero, String referent) {
        int next = 0;
        try {
            ResultSet rs = this.connect.prepareStatement("SELECT MAX(id) as id FROM Syndicat;").executeQuery();

            if (rs.next()) {
                next = rs.getInt("id") + 1;
            }

            PreparedStatement preparedStatement = this.connect.prepareStatement("INSERT INTO Syndicat VALUES (?, ?, ?, ?, ?);");
            preparedStatement.setInt(1, next);
            preparedStatement.setString(2, nom);
            preparedStatement.setString(3, referent);
            preparedStatement.setInt(4, numero);
            preparedStatement.setString(5, adresse);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * modifSyndicat.
     * Modifie les informations d'un syndicat.
     * @param s les nouvelles données du syndicat.
     */
    public void modifSyndicat(SyndicatEntity s){
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("UPDATE Syndicat SET nom = ?, referent = ?, numTel = ?, adresseMail = ? WHERE id = ?;");
            preparedStatement.setString(1, s.getNom());
            preparedStatement.setInt(2, s.getRef());
            preparedStatement.setString(3, s.getNumTel());
            preparedStatement.setString(4, s.getAdresseMail());
            preparedStatement.setInt(5, s.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * delete.
     * Supprime un syndicat.
     * @param syndic l'identifiant du syndicat.
     */
    public void delete(int syndic) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("DELETE FROM SYNDICAT WHERE id = ?;");
            preparedStatement.setInt(1, syndic);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            this.connect.rollback();
            e.printStackTrace();
        }
        this.connect.commit();
    }

    @Override
    public SyndicatEntity create(SyndicatEntity obj) {
        //TODO !
        return null;
    }

    @Override
    public void delete(SyndicatEntity obj) {
        //TODO !
    }
}
