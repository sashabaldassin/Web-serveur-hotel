package com.uca.dao;


import com.uca.core.ImmeubleCore;
import com.uca.entity.AppartEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AppartDAO  extends _Generic<AppartEntity> {

    /**
     * getAllApparts.
     * @return la liste de tous les appartements.
     */
    public ArrayList<AppartEntity> getAllApparts() {
        ArrayList<AppartEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Appartement ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                AppartEntity entity = new AppartEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setEtage(resultSet.getInt("etage"));
                entity.setNumero(resultSet.getInt("numero"));
                entity.setSuperficie(resultSet.getInt("superficie"));
                entity.setImmeuble(ImmeubleCore.getAllImmeubles().get(resultSet.getInt("immeuble")));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }


    /**
     * getImmeublesAppart.
     * @param id l'identifiant de l'immeuble.
     * @param personne la personne.
     * @return la liste de tous les appartements d'un immeuble dans lequel un utilisateur a une activité.
     */
    public ArrayList<AppartEntity> getImmeublesAppart(int id, int personne) {
        ArrayList<AppartEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT Appartement.* FROM Appartement, Occupation WHERE Appartement.immeuble = ? AND Occupation.personne=? AND Occupation.appartement=Appartement.id ORDER BY Appartement.numero ASC;");
            preparedStatement.setInt(1, id);
            preparedStatement.setInt(2, personne);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                AppartEntity entity = new AppartEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setEtage(resultSet.getInt("etage"));
                entity.setNumero(resultSet.getInt("numero"));
                entity.setSuperficie(resultSet.getInt("superficie"));
                entity.setImmeuble(ImmeubleCore.getAllImmeubles().get(resultSet.getInt("immeuble")));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }


    /**
     * getImmeublesAppart.
     * @param id l'identifiant d'un immeuble.
     * @return la liste de tous les appartements d'un immeuble.
     */
    public ArrayList<AppartEntity> getImmeublesAppart(int id) {
        ArrayList<AppartEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Appartement WHERE immeuble = ?  ORDER BY Appartement.numero ASC;");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                AppartEntity entity = new AppartEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setEtage(resultSet.getInt("etage"));
                entity.setNumero(resultSet.getInt("numero"));
                entity.setSuperficie(resultSet.getInt("superficie"));
                entity.setImmeuble(ImmeubleCore.getAllImmeubles().get(resultSet.getInt("immeuble")));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }


    /**
     * getAppart.
     * @param id l'identifiant d'un appartement.
     * @return les détails d'un appartement.
     */
    public AppartEntity getAppart(int id) {
        AppartEntity entity = new AppartEntity();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Appartement WHERE id = ?  ORDER BY Appartement.numero ASC;");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                entity.setId(resultSet.getInt("id"));
                entity.setEtage(resultSet.getInt("etage"));
                entity.setNumero(resultSet.getInt("numero"));
                entity.setSuperficie(resultSet.getInt("superficie"));
                entity.setImmeuble(ImmeubleCore.getAllImmeubles().get(resultSet.getInt("immeuble")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entity;
    }


    /**
     * getAcces.
     * @param idAppart l'identifiant d'un appartement.
     * @param idUser l'identifiant d'un utilisateur.
     * @return si un utilisateur a accès à l'appartement.
     */
    public static boolean getAcces(int idAppart, int idUser) {
        Connection connection = _Connector.getInstance();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Occupation WHERE Occupation.personne=? AND Occupation.appartement=?  ORDER BY Occupation.appartement ASC;");
            preparedStatement.setInt(2, idAppart);
            preparedStatement.setInt(1, idUser);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * modif.
     * Modifie les données d'un appartement.
     * @param a les nouvelles données de l'appartement.
     */
    public void modif(AppartEntity a) {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("UPDATE APPARTEMENT SET etage=?, numero=?, superficie=?, immeuble=? WHERE id=?");
            preparedStatement.setInt(1, a.getEtage());
            preparedStatement.setInt(2, a.getNumero());
            preparedStatement.setInt(3, a.getSuperficie());
            preparedStatement.setInt(4, a.getImmeuble().getId());
            preparedStatement.setInt(5, a.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    /**
     * delete.
     * Supprime l'accès à un appartement pour un utilisateur.
     * @param idAppart l'identifiant de l'appartement.
     * @param idUser l'identifiant de l'utilisateur.
     */
    public void delete(int idAppart, int idUser) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT status FROM OCCUPATION WHERE personne = ? AND appartement = ?;");
            preparedStatement.setInt(1, idUser);
            preparedStatement.setInt(1, idAppart);
            ResultSet resultSet = preparedStatement.executeQuery();
            //Si la personne est un locataire
            if(resultSet.getInt("status") == 1){
                preparedStatement = this.connect.prepareStatement("DELETE FROM OCCUPATION WHERE personne = ? AND appartement = ? AND status = 1;");
                preparedStatement.setInt(1, idUser);
                preparedStatement.setInt(1, idAppart);
                preparedStatement.executeUpdate();
                //Si la personne est propriétaire
            }

        } catch (SQLException e) {
            this.connect.rollback();
            e.printStackTrace();
        }
        this.connect.commit();
    }

    /**
     * deleteAppart.
     * Supprime un appartement.
     * @param id l'identifiant de l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public void deleteAppart(int id) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("DELETE FROM Appartement WHERE id=?;");
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            this.connect.rollback();
            e.printStackTrace();
        }
        this.connect.commit();
    }

    /**
     * add.
     * Ajoute un appartement à la base de données.
     * @param id l'identifiant de l'immeuble.
     * @param etage l'étage.
     * @param numero le numéro.
     * @param superficie la superficie.
     */
    public void add(int id, int etage, int numero, int superficie) {
        try {
            int suivant = -1;
            ResultSet resultSet = this.connect.prepareStatement("SELECT MAX(id) as id FROM Appartement;").executeQuery();

            //Indice du plus grand id dans la table appartement pour en ajouter un.
            if (resultSet.next()) {
                suivant = resultSet.getInt("id") + 1;
            }

            //Insertion de l'appartement dans l'immeuble.
            PreparedStatement  preparedStatement = this.connect.prepareStatement("INSERT INTO Appartement(id, etage, numero, superficie, immeuble) VALUES (?, ?, ?, ?, ?);");
            preparedStatement.setInt(1, suivant);
            preparedStatement.setInt(2, etage);
            preparedStatement.setInt(3, numero);
            preparedStatement.setInt(4, superficie);
            preparedStatement.setInt(5, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public AppartEntity create(AppartEntity obj) {
        //TODO !
        return null;
    }

    @Override
    public void delete(AppartEntity obj) {
        //TODO !
    }
    
}
