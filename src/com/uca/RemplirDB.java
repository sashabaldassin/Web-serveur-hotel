/**
 * Ce fichier a été créé afin de faire une base de données automatique quand nous faisons des tests
 * pour supprimer ou que nous changeons des données.
 * Grâce à ce fichier, tout est effectué automatiquement.
 */

package com.uca;

import com.uca.dao._Connector;
import com.uca.dao._Hash;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RemplirDB {
    public static void remplir() {
        Connection connection = _Connector.getInstance();
        try {

            PreparedStatement statement;

            statement = connection.prepareStatement("DELETE FROM Occupation;");
            statement.executeUpdate();

            statement = connection.prepareStatement("DELETE FROM Appartement");
            statement.executeUpdate();

            statement = connection.prepareStatement("DELETE FROM Immeuble");
            statement.executeUpdate();

            statement = connection.prepareStatement("DELETE FROM Syndicat");
            statement.executeUpdate();

            statement = connection.prepareStatement("DELETE FROM Personne");
            statement.executeUpdate();

            //Todo Remove me !
            statement = connection.prepareStatement("INSERT INTO Personne(id, prenom, nom, numTel, pseudo, mdp, isAdmin) VALUES (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?, ?);");
            statement.setInt(1, 0);
            statement.setString(2, "Theodore");
            statement.setString(3, "Muillerez");
            statement.setString(4, "0612345678");
            statement.setString(5, "TheoDu63");
            statement.setString(6, _Hash.sha256("JadoreTWS"));
            statement.setBoolean(7, true);

            statement.setInt(8, 1);
            statement.setString(9, "Lucas");
            statement.setString(10, "Battaglia");
            statement.setString(11, "0912345678");
            statement.setString(12, "lubattagli");
            statement.setString(13, _Hash.sha256("Azerty/2003;"));
            statement.setBoolean(14, false);

            statement.setInt(15, 2);
            statement.setString(16, "Sasha");
            statement.setString(17, "Baldassin");
            statement.setString(18, "0112345678");
            statement.setString(19, "sabaldassi");
            statement.setString(20, _Hash.sha256("Azerty/2005;"));
            statement.setBoolean(21, false);

            statement.setInt(22, 3);
            statement.setString(23, "Maxence");
            statement.setString(24, "Villiod");
            statement.setString(25, "0606060606");
            statement.setString(26, "mavilliod");
            statement.setString(27, _Hash.sha256("Azerty/2004;"));
            statement.setBoolean(28, false);

            statement.setInt(29, 4);
            statement.setString(30, "Léa");
            statement.setString(31, "Martin");
            statement.setString(32, "0678901234");
            statement.setString(33, "lea_martin");
            statement.setString(34, _Hash.sha256("L3aM4rt1n!"));
            statement.setBoolean(35, false);

            statement.setInt(36, 5);
            statement.setString(37, "Louis");
            statement.setString(38, "Garcia");
            statement.setString(39, "0687654321");
            statement.setString(40, "louisg");
            statement.setString(41, _Hash.sha256("Garcia21!"));
            statement.setBoolean(42, false);

            statement.setInt(43, 6);
            statement.setString(44, "Camille");
            statement.setString(45, "Lefèvre");
            statement.setString(46, "0678901678");
            statement.setString(47, "camilou");
            statement.setString(48, _Hash.sha256("Lefevre45!"));
            statement.setBoolean(49, false);

            statement.setInt(50, 7);
            statement.setString(51, "Hugo");
            statement.setString(52, "Moreau");
            statement.setString(53, "0645123789");
            statement.setString(54, "hugom");
            statement.setString(55, _Hash.sha256("Moreau789!"));
            statement.setBoolean(56, false);

            statement.setInt(57, 8);
            statement.setString(58, "Manon");
            statement.setString(59, "Roux");
            statement.setString(60, "0689456723");
            statement.setString(61, "manonr");
            statement.setString(62, _Hash.sha256("Roux123!"));
            statement.setBoolean(63, false);

            statement.setInt(64, 9);
            statement.setString(65, "Enzo");
            statement.setString(66, "Girard");
            statement.setString(67, "0678123456");
            statement.setString(68, "enzog");
            statement.setString(69, _Hash.sha256("Girard456!"));
            statement.setBoolean(70, false);

            statement.setInt(71, 10);
            statement.setString(72, "Clara");
            statement.setString(73, "Bonnet");
            statement.setString(74, "0678345678");
            statement.setString(75, "clarab");
            statement.setString(76, _Hash.sha256("Bonnet678!"));
            statement.setBoolean(77, false);

            statement.executeUpdate();




            statement = connection.prepareStatement("INSERT INTO Syndicat(id, nom, referent, numTel, adresseMail) VALUES (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?);");
            statement.setInt(1, 0);
            statement.setString(2, "MonSyndic");
            statement.setInt(3, 0);
            statement.setInt(4, 3631);
            statement.setString(5, "mon.syndic@etu.uca.fr");

            statement.setInt(6, 1);
            statement.setString(7, "SyndicatXYZ");
            statement.setInt(8, 2);
            statement.setInt(9, 3632);
            statement.setString(10, "Syndic.XYZ@etu.uca.fr");

            statement.setInt(11, 2);
            statement.setString(12, "SyndicatLMN");
            statement.setInt(13, 4);
            statement.setInt(14, 3633);
            statement.setString(15, "Syndic.LMN@etu.uca.fr");

            statement.setInt(16, 3);
            statement.setString(17, "SyndicatPQR");
            statement.setInt(18, 6);
            statement.setInt(19, 3634);
            statement.setString(20, "Syndic.PQR@etu.uca.fr");
            statement.executeUpdate();




            statement = connection.prepareStatement("INSERT INTO Immeuble(id, nom, adresse, syndicat, latitude, longitude) VALUES (?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?), (?, ?, ?, ?, ?, ?);");
            statement.setInt(1, 0);
            statement.setString(2, "MonImmeuble");
            statement.setString(3, "ISIMA Campus universitaire des Cézeaux 1 rue de la Chebarde CS 60026 63178 Aubière CEDEX");
            statement.setInt(4, 0);
            statement.setFloat(5, (float) 45.7613);
            statement.setFloat(6, (float) 3.1125);

            statement.setInt(7, 1);
            statement.setString(8, "Mon2Immeuble");
            statement.setString(9, "Route de SuperBesse, 63610 SUPER BESSE");
            statement.setInt(10, 0);
            statement.setFloat(11, (float) 45.5138);
            statement.setFloat(12, (float) 2.8529);

            statement.setInt(13, 2);
            statement.setString(14, "Les Jardins");
            statement.setString(15, "30 Rue du Faubourg Saint-Antoine, 75012 Paris, FRANCE");
            statement.setInt(16, 2);
            statement.setFloat(17, (float) 48.8524);
            statement.setFloat(18, (float) 2.3716);

            statement.setInt(19, 3);
            statement.setString(20, "Le Palais");
            statement.setString(21, "10 Avenue Foch, 75116 Paris, FRANCE");
            statement.setInt(22, 3);
            statement.setFloat(23, (float) 48.9639);
            statement.setFloat(24, (float) 2.2916);
            statement.executeUpdate();





            statement = connection.prepareStatement("INSERT INTO Appartement(id, etage, numero, superficie, immeuble) VALUES (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?), (?, ?, ?, ?, ?);");
            statement.setInt(1, 0);
            statement.setInt(2, 0);
            statement.setInt(3, 01);
            statement.setInt(4, 25);
            statement.setInt(5, 0);

            statement.setInt(6, 1);
            statement.setInt(7, 0);
            statement.setInt(8, 02);
            statement.setInt(9, 25);
            statement.setInt(10, 0);

            statement.setInt(11, 2);
            statement.setInt(12, 0);
            statement.setInt(13, 03);
            statement.setInt(14, 25);
            statement.setInt(15, 0);

            statement.setInt(16, 3);
            statement.setInt(17, 0);
            statement.setInt(18, 04);
            statement.setInt(19, 25);
            statement.setInt(20, 0);

            statement.setInt(21, 4);
            statement.setInt(22, 1);
            statement.setInt(23, 11);
            statement.setInt(24, 25);
            statement.setInt(25, 0);

            statement.setInt(26, 5);
            statement.setInt(27, 1);
            statement.setInt(28, 12);
            statement.setInt(29, 25);
            statement.setInt(30, 0);

            statement.setInt(31, 6);
            statement.setInt(32, 1);
            statement.setInt(33, 13);
            statement.setInt(34, 25);
            statement.setInt(35, 0);

            statement.setInt(36, 7);
            statement.setInt(37, 1);
            statement.setInt(38, 14);
            statement.setInt(39, 25);
            statement.setInt(40, 0);

            statement.setInt(41, 8);
            statement.setInt(42, 0);
            statement.setInt(43, 01);
            statement.setInt(44, 50);
            statement.setInt(45, 1);

            statement.setInt(46, 9);
            statement.setInt(47, 0);
            statement.setInt(48, 02);
            statement.setInt(49, 50);
            statement.setInt(50, 1);

            statement.setInt(51, 10);
            statement.setInt(52, 0);
            statement.setInt(53, 03);
            statement.setInt(54, 50);
            statement.setInt(55, 1);

            statement.setInt(56, 11);
            statement.setInt(57, 0);
            statement.setInt(58, 04);
            statement.setInt(59, 50);
            statement.setInt(60, 1);

            statement.setInt(61, 12);
            statement.setInt(62, 1);
            statement.setInt(63, 11);
            statement.setInt(64, 50);
            statement.setInt(65, 1);

            statement.setInt(66, 13);
            statement.setInt(67, 1);
            statement.setInt(68, 12);
            statement.setInt(69, 50);
            statement.setInt(70, 1);

            statement.setInt(71, 14);
            statement.setInt(72, 1);
            statement.setInt(73, 13);
            statement.setInt(74, 50);
            statement.setInt(75, 1);

            statement.setInt(76, 15);
            statement.setInt(77, 1);
            statement.setInt(78, 14);
            statement.setInt(79, 50);
            statement.setInt(80, 1);

            statement.setInt(81, 16);
            statement.setInt(82, 2);
            statement.setInt(83, 21);
            statement.setInt(84, 100);
            statement.setInt(85, 1);

            statement.setInt(86, 17);
            statement.setInt(87, 2);
            statement.setInt(88, 22);
            statement.setInt(89, 100);
            statement.setInt(90, 1);

            statement.setInt(91, 18);
            statement.setInt(92, 0);
            statement.setInt(93, 01);
            statement.setInt(94, 20);
            statement.setInt(95, 2);

            statement.setInt(96, 19);
            statement.setInt(97, 0);
            statement.setInt(98, 02);
            statement.setInt(99, 20);
            statement.setInt(100, 2);

            statement.setInt(101, 20);
            statement.setInt(102, 1);
            statement.setInt(103, 11);
            statement.setInt(104, 20);
            statement.setInt(105, 2);

            statement.setInt(106, 21);
            statement.setInt(107, 1);
            statement.setInt(108, 12);
            statement.setInt(109, 20);
            statement.setInt(110, 2);

            statement.setInt(111, 22);
            statement.setInt(112, 2);
            statement.setInt(113, 21);
            statement.setInt(114, 20);
            statement.setInt(115, 2);

            statement.setInt(116, 23);
            statement.setInt(117, 2);
            statement.setInt(118, 22);
            statement.setInt(119, 20);
            statement.setInt(120, 2);

            statement.setInt(121, 24);
            statement.setInt(122, 3);
            statement.setInt(123, 31);
            statement.setInt(124, 20);
            statement.setInt(125, 2);

            statement.setInt(126, 25);
            statement.setInt(127, 3);
            statement.setInt(128, 32);
            statement.setInt(129, 20);
            statement.setInt(130, 2);

            statement.setInt(131, 26);
            statement.setInt(132, 0);
            statement.setInt(133, 01);
            statement.setInt(134, 30);
            statement.setInt(135, 3);

            statement.setInt(136, 27);
            statement.setInt(137, 0);
            statement.setInt(138, 02);
            statement.setInt(139, 30);
            statement.setInt(140, 3);

            statement.setInt(141, 28);
            statement.setInt(142, 0);
            statement.setInt(143, 03);
            statement.setInt(144, 30);
            statement.setInt(145, 3);

            statement.setInt(146, 29);
            statement.setInt(147, 0);
            statement.setInt(148, 04);
            statement.setInt(149, 30);
            statement.setInt(150, 3);
            statement.executeUpdate();


            statement = connection.prepareStatement("INSERT INTO Occupation(personne, status, appartement) VALUES (?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?), (?, ?, ?),(?, ?, ?), (?, ?, ?), (?, ?, ?);");
            statement.setInt(1, 0);
            statement.setInt(2, 0);
            statement.setInt(3, 0);

            statement.setInt(4, 2);
            statement.setInt(5, 0);
            statement.setInt(6, 2);

            statement.setInt(7, 10);
            statement.setInt(8, 0);
            statement.setInt(9, 3);

            statement.setInt(10, 4);
            statement.setInt(11, 0);
            statement.setInt(12, 4);

            statement.setInt(13, 6);
            statement.setInt(14, 0);
            statement.setInt(15, 6);

            statement.setInt(16, 7);
            statement.setInt(17, 0);
            statement.setInt(18, 7);

            statement.setInt(19, 8);
            statement.setInt(20, 0);
            statement.setInt(21, 8);

            statement.setInt(22, 9);
            statement.setInt(23, 0);
            statement.setInt(24, 9);

            statement.setInt(25, 4);
            statement.setInt(26, 0);
            statement.setInt(27, 10);

            statement.setInt(28, 1);
            statement.setInt(29, 0);
            statement.setInt(30, 14);

            statement.setInt(31, 7);
            statement.setInt(32, 0);
            statement.setInt(33, 15);

            statement.setInt(34, 8);
            statement.setInt(35, 0);
            statement.setInt(36, 16);

            statement.setInt(37, 4);
            statement.setInt(38, 0);
            statement.setInt(39, 17);

            statement.setInt(40, 9);
            statement.setInt(41, 0);
            statement.setInt(42, 18);

            statement.setInt(43, 5);
            statement.setInt(44, 0);
            statement.setInt(45, 19);

            statement.setInt(46, 6);
            statement.setInt(47, 0);
            statement.setInt(48, 20);

            statement.setInt(49, 4);
            statement.setInt(50, 0);
            statement.setInt(51, 21);

            statement.setInt(52, 4);
            statement.setInt(53, 0);
            statement.setInt(54, 22);

            statement.setInt(55, 1);
            statement.setInt(56, 0);
            statement.setInt(57, 23);

            statement.setInt(58, 8);
            statement.setInt(59, 0);
            statement.setInt(60, 24);

            statement.setInt(61, 0);
            statement.setInt(62, 0);
            statement.setInt(63, 26);

            statement.setInt(64, 10);
            statement.setInt(65, 0);
            statement.setInt(66, 28);

            statement.setInt(67, 10);
            statement.setInt(68, 0);
            statement.setInt(69, 29);

            statement.setInt(70, 9);
            statement.setInt(71, 1);
            statement.setInt(72, 1);

            statement.setInt(73, 3);
            statement.setInt(74, 1);
            statement.setInt(75, 2);

            statement.setInt(76, 1);
            statement.setInt(77, 1);
            statement.setInt(78, 3);

            statement.setInt(79, 9);
            statement.setInt(80, 1);
            statement.setInt(81, 6);

            statement.setInt(82, 10);
            statement.setInt(83, 1);
            statement.setInt(84, 7);

            statement.setInt(85, 0);
            statement.setInt(86, 1);
            statement.setInt(87, 8);

            statement.setInt(88, 1);
            statement.setInt(89, 1);
            statement.setInt(90, 9);

            statement.setInt(91, 0);
            statement.setInt(92, 1);
            statement.setInt(93, 10);

            statement.setInt(94, 6);
            statement.setInt(95, 1);
            statement.setInt(96, 11);

            statement.setInt(97, 6);
            statement.setInt(98, 1);
            statement.setInt(99, 12);

            statement.setInt(100, 2);
            statement.setInt(101, 1);
            statement.setInt(102, 13);

            statement.setInt(103, 6);
            statement.setInt(104, 1);
            statement.setInt(105, 15);

            statement.setInt(106, 5);
            statement.setInt(107, 1);
            statement.setInt(108, 16);

            statement.setInt(109, 8);
            statement.setInt(110, 1);
            statement.setInt(111, 18);

            statement.setInt(112, 8);
            statement.setInt(113, 1);
            statement.setInt(114, 19);

            statement.setInt(115, 1);
            statement.setInt(116, 1);
            statement.setInt(117, 20);

            statement.setInt(118, 3);
            statement.setInt(119, 1);
            statement.setInt(120, 21);

            statement.setInt(121, 2);
            statement.setInt(122, 1);
            statement.setInt(123, 22);

            statement.setInt(124, 6);
            statement.setInt(125, 1);
            statement.setInt(126, 23);

            statement.setInt(127, 8);
            statement.setInt(128, 1);
            statement.setInt(129, 25);

            statement.setInt(130, 0);
            statement.setInt(131, 1);
            statement.setInt(132, 26);

            statement.setInt(133, 4);
            statement.setInt(134, 1);
            statement.setInt(135, 27);

            statement.setInt(136, 3);
            statement.setInt(137, 1);
            statement.setInt(138, 29);

            statement.setInt(139, 2);
            statement.setInt(140, 0);
            statement.setInt(141, 7);

            statement.executeUpdate();

            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
