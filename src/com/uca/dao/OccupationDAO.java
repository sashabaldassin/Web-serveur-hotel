package com.uca.dao;

import com.uca.core.PersonneCore;
import com.uca.entity.ImmeubleEntity;
import com.uca.entity.OccupationEntity;
import com.uca.entity.PersonneEntity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OccupationDAO extends _Generic<OccupationEntity>  {


    /**
     * getAllOccupations.
     * @return la liste de toutes les occupations.
     */
    public ArrayList<OccupationEntity> getAllOccupations() {
        ArrayList<OccupationEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Occupation ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                OccupationEntity entity = new OccupationEntity(resultSet.getInt("appartement"), resultSet.getInt("status"), resultSet.getInt("Personne"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }


    /**
     * statistiqueG.
     * @return les statistiques générales.
     */
    public float statistiqueG(){
        float stat;
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT COUNT(DISTINCT appartement) as nb FROM Occupation WHERE status=0;");
            ResultSet resultSet = preparedStatement.executeQuery();

            preparedStatement = this.connect.prepareStatement("SELECT COUNT(*) as nb FROM Appartement;");
            ResultSet rs = preparedStatement.executeQuery();

            if (resultSet.next() && rs.next()){
                return stat = (float) resultSet.getInt("nb") / (float) rs.getInt("nb") * 100;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * statistiqueI.
     * @param immeubles la liste des immeubles.
     * @return les statistiques par immeuble.
     */
    public Map<String, Float> statistiqueI(List<ImmeubleEntity> immeubles){
        Map<String, Float> stats = new HashMap<>();
        try {
            for (ImmeubleEntity immeuble : immeubles) {
                float stat = 0;
                PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT COUNT(DISTINCT appartement) as nb FROM Occupation, Appartement WHERE Occupation.appartement=Appartement.id AND Appartement.immeuble = ? AND status=0;");
                preparedStatement.setInt(1, immeuble.getId());
                ResultSet resultSet = preparedStatement.executeQuery();

                preparedStatement = this.connect.prepareStatement("SELECT COUNT(*) as nb FROM Appartement WHERE immeuble=?;");
                preparedStatement.setInt(1, immeuble.getId());
                ResultSet rs = preparedStatement.executeQuery();

                if (resultSet.next() && rs.next()) {
                    stats.put(String.format("%d" , immeuble.getId()), (float) resultSet.getInt("nb") / (float) rs.getInt("nb") * 100);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    /**
     * getOccupations.
     * @param id l'identifiant de l'appartement.
     * @param status le statut de la personne.
     * @return la liste de personnes ayant le statut dans l'appartement.
     */
    public ArrayList<PersonneEntity> getOccupations(int id, int status) {
        ArrayList<PersonneEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT Personne FROM Occupation WHERE appartement=? AND status=? ORDER BY personne ASC;");
            preparedStatement.setInt(1, id);
            preparedStatement.setInt(2, status);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                entities.add(PersonneCore.getCompte(resultSet.getInt("Personne")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    @Override
    public OccupationEntity create(OccupationEntity obj) {
        //TODO !
        return null;
    }

    /**
     * delete.
     * @param obj l'occupation à supprimer.
     * @throws SQLException en cas d'erreur de requête.
     */
    @Override
    public void delete(OccupationEntity obj) throws SQLException {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("DELETE FROM OCCUPATION WHERE personne =? AND appartement=? AND Status=?;");
            preparedStatement.setInt(1, obj.getPersonne());
            preparedStatement.setInt(2, obj.getAppartement());
            preparedStatement.setInt(3, obj.getStatus());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            // dès qu'une exception SQL est levée, il faut annuler la transaction
            this.connect.rollback();
            System.out.println(e);
            // on propage l'exception
            throw e;
        }

        this.connect.commit();
    }
}
