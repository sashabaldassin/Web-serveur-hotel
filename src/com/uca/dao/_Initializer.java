package com.uca.dao;

import java.sql.*;

public class _Initializer {

    public static void Init(){
        Connection connection = _Connector.getInstance();

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS Personne(id INT PRIMARY KEY NOT NULL, nom VARCHAR(100), prenom VARCHAR(100), numTel NUMBER, pseudo VARCHAR(100) UNIQUE, mdp VARCHAR(100), isAdmin BOOLEAN);");
            statement.executeUpdate();

            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS Syndicat(id INT PRIMARY KEY NOT NULL, nom VARCHAR(100), referent INT, numTel NUMBER, adresseMail VARCHAR(255), FOREIGN KEY (referent) REFERENCES Personne(id) ON DELETE CASCADE ON UPDATE CASCADE);");
            statement.executeUpdate();

            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS Immeuble(id INT PRIMARY KEY NOT NULL, nom VARCHAR(100), adresse VARCHAR(255), syndicat INT, latitude DECIMAL, longitude DECIMAL, FOREIGN KEY (syndicat) REFERENCES Syndicat(id) ON DELETE CASCADE ON UPDATE CASCADE);");
            statement.executeUpdate();

            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS Appartement(id INT PRIMARY KEY NOT NULL, etage INT, numero NUMBER, superficie NUMBER, immeuble INT, FOREIGN KEY (immeuble) REFERENCES Immeuble(id) ON DELETE CASCADE ON UPDATE CASCADE);");
            statement.executeUpdate();

            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS Occupation(personne INT NOT NULL, status INT, appartement INT NOT NULL, FOREIGN KEY (personne) REFERENCES Personne(id) ON DELETE CASCADE ON UPDATE CASCADE, FOREIGN KEY (appartement) REFERENCES Appartement(id) ON DELETE CASCADE ON UPDATE CASCADE);");
            statement.executeUpdate();

        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database !");
        }
    }
}
