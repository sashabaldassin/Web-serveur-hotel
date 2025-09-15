<!--Page affichant le formulaire pour modifier un compte -->

<#import "/utils.ftl" as u>
<@u.page>
    <h2>Mon compte</h2>
    <form action="/modification" method="POST">
        <fieldset>
            <label for="prenom"> Prénom </label>
            <input type="text" name="prenom" value="${personne.getPrenom()}"/>
            <label for="nom"> Nom </label>
            <input type="text" name="nom" value="${personne.getNom()}"/>
            <!-- Le pseudo n'est pas modifiable car il est unique dans la base de données -->
            <label for="pseudo"> Pseudo </label>
            <input type="text" name="pseudo" value="${personne.getPseudo()}" readonly/>
            <label for="mdp"> Mot de passe </label>
            <input type="text" name="mdp" id="mdp"/>
            <label for="numero"> Numéro de téléphone </label>
            <input type="text" name="numero" value="${personne.getNumTel()}"/>
            <input type="submit" value="Sauvegarder" />
            </fieldset>
    </form>

</@u.page>


