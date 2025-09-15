package com.uca.dao;

import com.uca.core.SyndicatCore;
import com.uca.entity.ImmeubleEntity;

import java.sql.*;
import java.util.ArrayList;

public class ImmeubleDAO extends _Generic<ImmeubleEntity> {


    /**
     * getAllImmeubles.
     * @return la liste de tous les immeubles.
     */
    public ArrayList<ImmeubleEntity> getAllImmeubles() {
        ArrayList<ImmeubleEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Immeuble ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                ImmeubleEntity entity = new ImmeubleEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setAdresse(resultSet.getString("adresse"));
                entity.setSyndicat(SyndicatCore.getAllSyndicats().get(resultSet.getInt("syndicat")));
                entity.setLatitude(resultSet.getFloat("latitude"));
                entity.setLongitude(resultSet.getFloat("longitude"));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return entities;
    }

    /**
     * getPersonnesImmeubles.
     * @param personne la personne.
     * @param status le statut.
     * @return la liste des immeubles dans lequel les utilisateurs ont un certain statut.
     */
    public ArrayList<ImmeubleEntity> getPersonneImmeubles(int personne, int status) {
        ArrayList<ImmeubleEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT DISTINCT * FROM Immeuble, Occupation, Appartement WHERE Occupation.personne=? AND Occupation.status=? AND Occupation.appartement=Appartement.id AND Appartement.immeuble=Immeuble.id ORDER BY id ASC;");
            preparedStatement.setInt(1, personne);
            preparedStatement.setInt(2, status);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                ImmeubleEntity entity = new ImmeubleEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setAdresse(resultSet.getString("adresse"));
                entity.setSyndicat(SyndicatCore.getAllSyndicats().get(resultSet.getInt("syndicat")));
                entity.setLatitude(resultSet.getFloat("latitude"));
                entity.setLongitude(resultSet.getFloat("longitude"));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    /**
     * getDetailImmeuble.
     * @param id l'identifiant des immeubles.
     * @return les détails d'un immeuble.
     */
    public ImmeubleEntity getDetailImmeuble(int id) {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Immeuble WHERE id=?;");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                ImmeubleEntity entity = new ImmeubleEntity();
                entity.setId(resultSet.getInt("id"));
                entity.setNom(resultSet.getString("nom"));
                entity.setAdresse(resultSet.getString("adresse"));
                entity.setSyndicat(SyndicatCore.getAllSyndicats().get(resultSet.getInt("syndicat")));
                entity.setLatitude(resultSet.getFloat("latitude"));
                entity.setLongitude(resultSet.getFloat("longitude"));

                return entity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * delete.
     * Supprime un immeuble.
     * @param obj l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public void delete(ImmeubleEntity obj) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("DELETE FROM Immeuble WHERE id=?;");
            preparedStatement.setInt(1, obj.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            this.connect.rollback();
            e.printStackTrace();
        }
        this.connect.commit();
    }


    @Override
    public ImmeubleEntity create(ImmeubleEntity obj) {
        //TODO !
        return null;
    }

    /**
     * modif.
     * Modifie un immeuble.
     * @param obj l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public void modif(ImmeubleEntity obj) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("UPDATE IMMEUBLE SET  nom = ?, adresse=?, syndicat=?,longitude=?, latitude=? WHERE id=?;");
            preparedStatement.setString(1, obj.getNom());
            preparedStatement.setString(2, obj.getNom());
            preparedStatement.setInt(3, obj.getSyndic());
            preparedStatement.setFloat(4, obj.getLongitude());
            preparedStatement.setFloat(5, obj.getLatitude());
            preparedStatement.setInt(6, obj.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            this.connect.rollback();
            e.printStackTrace();
        }
        this.connect.commit();
    }


    /**
     * delete.
     * Supprime un immeuble.
     * @param id l'identifiant de l'immeuble.
     * @throws SQLException en cas d'erreur de requête.
     */
    public void delete(int id) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("DELETE FROM Immeuble WHERE id=?;");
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
     * Ajoute un immeuble à la base de données.
     * @param nom le nom.
     * @param adresse l'adresse.
     * @param syndicat le synicat.
     * @param latitude la latitude.
     * @param longitude la longitude.
     * @param etage l'étage.
     * @param numero le numéro.
     * @param superficie la superficie.
     */
    public void add(String nom, String adresse, int syndicat, int latitude, int longitude, int etage, int numero, int superficie) {
        int next = 0;
        try {
            ResultSet rs = this.connect.prepareStatement("SELECT MAX(id) as id FROM Immeuble;").executeQuery();

            if (rs.next()) {
                next = rs.getInt("id") + 1;
            }

            //On ajoute le nouvel immeuble
            PreparedStatement preparedStatement = this.connect.prepareStatement("INSERT INTO Immeuble(id, nom, adresse, syndicat, longitude, latitude) VALUES (?, ?, ?, ?, ?, ?);");
            preparedStatement.setInt(1, next);
            preparedStatement.setString(2, nom);
            preparedStatement.setString(3, adresse);
            preparedStatement.setInt(4, syndicat);
            preparedStatement.setInt(5, latitude);
            preparedStatement.setInt(6, longitude);
            preparedStatement.executeUpdate();

            int suivant = -1;
            ResultSet resultSet = this.connect.prepareStatement("SELECT MAX(id) as id FROM Appartement;").executeQuery();

            //Indice du plus grand id dans la table appartement pour en ajouter un.
            if (resultSet.next()) {
                suivant = resultSet.getInt("id") + 1;
            }

            //Insertion de l'appartement dans l'immeuble.
            preparedStatement = this.connect.prepareStatement("INSERT INTO Appartement(id, etage, numero, superficie, immeuble) VALUES (?, ?, ?, ?, ?);");
            preparedStatement.setInt(1, suivant);
            preparedStatement.setInt(2, etage);
            preparedStatement.setInt(3, numero);
            preparedStatement.setInt(4, superficie);
            preparedStatement.setInt(5, next);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
