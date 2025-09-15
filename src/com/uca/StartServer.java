package com.uca;

import com.uca.gui.*;
import com.uca.entity.*;
import com.uca.dao.*;
import com.uca.core.*;

import spark.Session;


import static spark.Spark.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class StartServer {

    public static void main(String[] args) {
        // Configurer Spark
        staticFiles.location("/static/");
        port(8081);

        before((request, response) -> {
            Session session = request.session();
            session.maxInactiveInterval(60 * 30); // 30 minutes
        });

        _Initializer.Init();

        // Définir nos routes

        //************************************/
        /* Liste des entités pour les admins */
        //*************************************/

        /**
         * Page affichant la liste de toutes les personnes.
         */
        get("/liste/personne", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return PersonneGUI.getAllPersonnes(session.attribute("admin"));
        });





        /**
         * Page affichant le formulaire pour modifier les informations personnelles.
         */
        get("/personne/modif", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return PersonneGUI.getCompteModif(Integer.parseInt(req.queryParams("id")), session.attribute("admin"));
        });




//***************************************************SYNDICATS************************************************************************/





        /**
         * Page affichant la liste de tous les syndicats.
         */
        get("/liste/syndicat", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return SyndicatGUI.getAllSyndicats(session.attribute("admin"));
        });

        /**
         * Requête affichant la page pour créer un nouveau syndicat.
         */
        get("/syndicat/add", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return SyndicatGUI.getAdd(session.attribute("admin"));
        });


        /**
         * Requête pour ajouter un nouveau syndicat.
         */
        post("/syndicat/add", (req, res)->{
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            String nom = "";
            String adresse = "";
            int num = -1;
            String ref = ";";
            try {
                nom = req.queryParams("nom");
                adresse = req.queryParams("adresse");
                num = Integer.parseInt(req.queryParams("num"));
                ref = req.queryParams("referent");
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            SyndicatCore.add(nom, adresse, num, ref);
            return SyndicatGUI.getAllSyndicats(session.attribute("admin"));
        });



        /**
         * Requête affichant la page pour modifier un syndicat.
         */
        get("/syndicat/modif", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return SyndicatGUI.getModif(SyndicatCore.getSyndicat(Integer.parseInt(req.queryParams("id"))), session.attribute("admin"));
        });


        /**
         * Requête pour modifier un syndicat.
         */
        post("/syndicat/modification", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            String nom = "";
            String adresse = "";
            int referent = -1;
            String numTel = "";
            int id = -1;
            try {
                id = Integer.parseInt(req.queryParams("id"));
                nom = req.queryParams("nom");
                adresse = req.queryParams("mail");
                referent = Integer.parseInt(req.queryParams("referent"));
                numTel = req.queryParams("numero");

            } catch (Exception e) {

                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }


            SyndicatCore.modifSyndicat(new SyndicatEntity(id, nom, numTel, adresse, referent));

            return SyndicatGUI.getAllSyndicats(session.attribute("admin"));
        });


        /**
         * Requête pour supprimer un syndicat.
         */
        post("/syndicat/delete", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int syndic= Integer.parseInt(req.queryParams("idSyndic"));
            SyndicatCore.delete(syndic);

            return SyndicatGUI.getAllSyndicats(session.attribute("admin"));
        });









//****************************************************APPARTEMENTS*********************************************************************/






        /**
         * Page affichant la liste de tous les appartements.
         */
        get("/liste/appartement", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return AppartGUI.getAllApparts(session.attribute("admin"));
        });

        /**
         * Requête pour supprimer un appartement.
         */
        post("/appartement/delete", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int appartId = Integer.parseInt(req.queryParams("idAppart"));
            AppartCore.delete(appartId);
            res.redirect("http://localhost:8081/liste/appartement");
            return null;
        });

        /**
         * Page affichant la liste de tous les appartements d'un immeuble.
         */
        get("/liste/appartements/:id", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return AppartGUI.getApparts(Integer.parseInt(req.params("id")), session.attribute("admin"));
        });


        /**
         * Affiche la page pour ajouter un appartement.
         */
        get("appartement/add", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int id = Integer.parseInt(req.queryParams("id"));
            return AppartGUI.getAdd(id, session.attribute("admin"));
        });

        /**
         * Requête pour ajouter un nouvel appartement.
         */
        post("appart/add", (req, res)->{
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int idImmeuble = -1;
            int etage = -1;
            int numero = -1;
            int superficie = -1;
            try {
                idImmeuble = Integer.parseInt(req.queryParams("id"));
                etage = Integer.parseInt(req.queryParams("etage"));
                numero = Integer.parseInt(req.queryParams("numero"));
                superficie = Integer.parseInt(req.queryParams("superficie"));
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            AppartCore.add(idImmeuble, etage, numero, superficie);
            return AppartGUI.getAllApparts(session.attribute("admin"));
        });

        /**
         * Affiche la page pour modifier un appartement.
         */
        get("appartement/modif", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int id = Integer.parseInt(req.queryParams("id"));
            return AppartGUI.getModif(id, session.attribute("admin"));
        });

        /**
         * Requête pour modifier appartement.
         */
        post("appart/modif", (req, res)->{
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int id = -1;
            int etage = -1;
            int numero = -1;
            int superficie = -1;
            int idImmeuble = -1;
            try {
                id = Integer.parseInt(req.queryParams("id"));
                idImmeuble = Integer.parseInt(req.queryParams("idImmeuble"));
                etage = Integer.parseInt(req.queryParams("etage"));
                numero = Integer.parseInt(req.queryParams("numero"));
                superficie = Integer.parseInt(req.queryParams("superficie"));
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            AppartCore.modif(new AppartEntity(id, etage, numero, superficie, ImmeubleCore.getDetailImmeuble(idImmeuble)));
            return AppartGUI.getAllApparts(session.attribute("admin"));
        });







        //*******************************************IMMEUBLES************************************************************/






        /**
         * Affiche la page pour ajouter un immeuble.
         */
        get("immeuble/add", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return ImmeubleGUI.getAdd(session.attribute("admin"));
        });

        /**
         * Requête pour ajouter un nouvel immeuble.
         */
        post("immeuble/add", (req, res)->{
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            String nom = "";
            String adresse = "";
            int longitude = -1;
            int latitude = -1;
            int syndicat = -1;

            int etage = -1;
            int numero = -1;
            int superficie = -1;
            try {
                nom = req.queryParams("nom");
                adresse = req.queryParams("adresse");
                longitude = Integer.parseInt(req.queryParams("longitude"));
                latitude = Integer.parseInt(req.queryParams("latitude"));
                syndicat = Integer.parseInt(req.queryParams("syndicat"));
                etage = Integer.parseInt(req.queryParams("etage"));
                numero = Integer.parseInt(req.queryParams("numero"));
                superficie = Integer.parseInt(req.queryParams("superficie"));
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            ImmeubleCore.add(nom, adresse, syndicat, latitude, longitude, etage, numero, superficie);
            res.redirect("/liste/appartement");
            return null;
        });

        /**
         * Requête affichant la page pour modifier un immeuble.
         */
        get("/immeuble/modif", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || session.attribute("admin").equals(false)) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return ImmeubleGUI.getModif(ImmeubleCore.getDetailImmeuble(Integer.parseInt(req.queryParams("id"))), session.attribute("admin"));
        });

        /**
         * Requête pour modifier un immeuble.
         */
        post("immeuble/modif", (req, res)->{
            Session session = req.session(true);
            if (session.attribute("admin") == null || ! (boolean) session.attribute("admin")) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            String nom = "";
            String adresse = "";
            float longitude = -1;
            float latitude = -1;
            int syndicat = -1;
            int id = 0;

            try {
                nom = req.queryParams("nom");
                adresse = req.queryParams("adresse");
                longitude = Float.parseFloat(req.queryParams("longitude"));
                latitude = Float.parseFloat(req.queryParams("latitude"));
                syndicat = Integer.parseInt(req.queryParams("syndicat"));
                id = Integer.parseInt(req.queryParams("id"));
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            ImmeubleCore.modif(new ImmeubleEntity(nom, adresse, id, syndicat, latitude, longitude));
            res.redirect("/statistique");
            return null;
        });

        /**
         * Requête pour supprimer un immeuble.
         */
        post("/immeuble/delete", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int immeubleId = Integer.parseInt(req.queryParams("idImmeuble"));
            ImmeubleCore.delete(immeubleId);
            res.redirect("http://localhost:8081/statistique");
            return null;
        });



        //********************************************STATISTIQUES************************************************************/






        /**
         * Page affichant les statistiques.
         */
        get("/statistique", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return StatistiqueGUI.getStatGeneral(session.attribute("admin"));
        });







        //*************************************************Personnes************************************************************/






        /**
         * Requête pour supprimer une personne.
         */
        post("/personne/delete", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int user = -1;
            try{
                user = Integer.parseInt(req.queryParams("personne"));
            } catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }
            PersonneCore.modifCompte(new PersonneEntity(user, null, null, null, null), null);

            if(!(boolean) session.attribute("admin")) {
                res.redirect("/", 302);
                return null;
            }
            return PersonneGUI.getAllPersonnes(session.attribute("admin"));
        });


        /**
         * Afficher la page pour ajouter une nouvelle personne.
         */
        get("/personne/add", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return PersonneGUI.addPersonne(session.attribute("admin"));
        });


        /**
         * Ajouter une nouvelle personne.
         */
        post("/personne/add", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            String nom = "";
            String prenom = "";
            String pseudo = "";
            String mdp = "";
            String NumTel = "";
            int appart = -1;
            int status = 0;

            try{
                nom = req.queryParams("lastname");
                prenom = req.queryParams("firstname");
                pseudo = req.queryParams("username");
                mdp = req.queryParams("userpwd");
                NumTel = req.queryParams("usertel");
                appart = Integer.parseInt(req.queryParams("appartement"));
                appart = Integer.parseInt(req.queryParams("status"));
            }  catch (Exception e) {
                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }

            PersonneEntity p = new PersonneEntity(-1, nom, prenom, NumTel, pseudo);
            OccupationEntity o = new OccupationEntity(appart, status, -1);

            new PersonneDAO().addPersonne(p, mdp, o);

            return StatistiqueGUI.getStatGeneral(session.attribute("admin"));
        });




        //***********************************************************************************************************************/
        //*********************************************** liste des URI pour tous ***********************************************/
        //***********************************************************************************************************************/



        //***********************************************************************************************************************/
        //***************************************************** Immeubles *******************************************************/
        //***********************************************************************************************************************/


        /**
         * Index de la page, affiche l'authentification ou la liste des immeubles.
         */
        get("/", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            if(session.attribute("admin") == null){
                return IndexGUI.getIndex(ImmeubleCore.getAllImmeubles(), false);
            }
            // Votre logique de route ici
            return IndexGUI.getIndex(ImmeubleCore.getAllImmeubles(), session.attribute("admin"));
        });


        /**
         * Page affichant les immeubles dans lequel l'utilisateur est propriétaire.
         */
        get("/proprietaire", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return ImmeubleGUI.getPersonneImmeubles(session.attribute("user"), 1, session.attribute("admin"));
        });


        /**
         * Page affichant les immeubles dans lequel l'utilisateur est locataire.
         */
        get("/locataire", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return ImmeubleGUI.getPersonneImmeubles(session.attribute("user"), 0, session.attribute("admin"));
        });


        /**
         * Page affichant les détails d'un immeuble.
         */
            get("/immeuble/:id", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || !ImmeubleCore.hasAcces(Integer.parseInt(req.params(":id")), session.attribute("user") )) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }

            return ImmeubleGUI.getDetailImmeuble(Integer.parseInt(req.params(":id")), session.attribute("admin"));
        });


        //***********************************************************************************************************************/
        //*************************************************** Appartements ******************************************************/
        //***********************************************************************************************************************/


        /**
         * Page affichant la liste de tous les appartements d'un immeuble.
         */
        get("/appartements/:id", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if (session.attribute("user") == null || !ImmeubleCore.hasAcces(Integer.parseInt(req.params(":id")), session.attribute("user"))) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return AppartGUI.getListeAppart(Integer.parseInt(req.params(":id")), session.attribute("user"), session.attribute("admin"));
        });


        /**
         * Page affichant les détails d'un appartement.
         */
        get("/appartement/:id", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            // Vérifier si la session est créée
            if ((session.attribute("user") == null) || (!AppartCore.acces(Integer.parseInt(req.params(":id")), session.attribute("user")) && !(boolean)session.attribute("admin"))) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return AppartGUI.getAppart(Integer.parseInt(req.params(":id")), session.attribute("admin"));
        });


        /**
         * Requête pour rompre un bail sur un appartement.
         */
        post("/appart/delete", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            int appartId = Integer.parseInt(req.queryParams("idAppart"));
            int PersonneId = Integer.parseInt(req.queryParams("idPersonne"));
            OccupationCore.delete(new OccupationEntity(appartId, 0, PersonneId));
            res.redirect("http://localhost:8081/appartements/" + appartId);
            return null;
        });



        //***********************************************************************************************************************/
        //****************************************************** Syndicat *******************************************************/
        //***********************************************************************************************************************/


        /**
         * Page affichant un syndicat.
         */
        get("/syndicat/:id", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return SyndicatGUI.getSyndicat(Integer.parseInt(req.params(":id")), session.attribute("admin"));
        });



        //***********************************************************************************************************************/
        //****************************************************** Connexion ******************************************************/
        //***********************************************************************************************************************/


        /**
         * Page affichant le formulaire pour se connecter.
         */
        get("/connection", (req, res) -> {
            String ref = req.queryParams("ref") != null ? req.queryParams("ref") : "";
            return ConnectionGUI.getConnections(ref);
        });

        /**
         * Requête pour se connecter au site.
         */
        post("/connection", (req, res) -> {
            // Récupérer les valeurs des champs du formulaire depuis la requête
            String username = req.queryParams("username");
            String password = _Hash.sha256(req.queryParams("userpwd"));
            String ref = req.queryParams("ref");

            Connection connection = _Connector.getInstance();

            // Init articles table
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT id, isAdmin FROM Personne WHERE pseudo=? AND mdp=?;");
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Session session = req.session(true);
                session.attribute("user", resultSet.getInt("id"));
                session.attribute("username", username);
                session.attribute("admin", resultSet.getBoolean("isAdmin"));
                // Si les identifiants sont valides, rediriger vers une autre page ou effectuer
                // d'autres actions

                String path = "http://localhost:8081" + ref;
                res.status(301);
                res.redirect(path);
                return null;
            } else {
                return "Erreur de mots de passe ou d'identifiant.";
            }
        });


        /**
         * Page retournant à la page de connexion en déconnectant l'utilisateur.
         */
        get("/deconexion", (req, res) -> {
            // Obtenir ou créer une session
            Session session = req.session(true);

            if (session != null) {
                session.invalidate(); // Détruire la session
            }
            res.redirect("http://localhost:8081/");
            return null;
        });

        //***********************************************************************************************************************/
        //****************************************************** Compte *********************************************************/
        //***********************************************************************************************************************/

        /**
         * Page affichant le compte de l'utilisateur.
         */
        get("/account", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return PersonneGUI.getCompte(session.attribute("user"), session.attribute("admin"));
        });


        /**
         * Page affichant le formulaire pour modifier les informations personnelles.
         */
        get("/modification", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            return PersonneGUI.getCompteModif(session.attribute("user"), session.attribute("admin"));
        });


        /**
         * Requête pour modifier les informations du compte.
         */
        post("/modification", (req, res) -> {
            Session session = req.session(true);
            if (session.attribute("user") == null) {
                String currentUrl = req.pathInfo();
                String encodedUrl = java.net.URLEncoder.encode(currentUrl, "UTF-8");
                res.redirect("http://localhost:8081/connection?ref=" + encodedUrl);
                return null;
            }
            String prenom = "";
            String nom = "";
            String pseudo = "";
            String mdp = "";
            String numTel = "";
            try {
                prenom = req.queryParams("prenom");
                nom = req.queryParams("nom");
                pseudo = req.queryParams("pseudo");
                numTel = req.queryParams("numero");
                if(!req.queryParams("mdp").equals("")){
                    mdp = _Hash.sha256(req.queryParams("mdp"));
                }
            } catch (Exception e) {

                halt(400, "un paramètre est manquant ou n'est pas au bon format");
            }

            if(mdp.equals("")){

                PersonneCore.modifCompte(new PersonneEntity(session.attribute("user"),nom, prenom, numTel, pseudo));
            }
            //Modifier le mot de passe
            else{
                PersonneCore.modifCompte(new PersonneEntity(session.attribute("user"),nom, prenom, numTel, pseudo), mdp);
            }

            return PersonneGUI.getCompte(session.attribute("user"), session.attribute("admin"));
        });




        /**
         * Requête afin de remplir la base de données.
         */
        get("/remplir", (req, res) -> {
            Session session = req.session(true);

            RemplirDB.remplir();

            if (session.attribute("admin") == null) {
                return IndexGUI.getIndex(ImmeubleCore.getAllImmeubles(), false);
            }
            else
            {
                return IndexGUI.getIndex(ImmeubleCore.getAllImmeubles(), session.attribute("admin"));
            }

        });


        /**
         * Page affichant les mentions.
         */
        get("/mention", (req, res) -> {
            Session session = req.session(true);

            if (session.attribute("admin") == null) {
                return IndexGUI.getMention( false);
            }
            else
            {
                return IndexGUI.getMention(session.attribute("admin"));
            }

        });

    }
}
