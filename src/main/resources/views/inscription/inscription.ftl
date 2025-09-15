<!--Page pour l'inscription d'une nouvelle personne -->

<#import "/utils.ftl" as u>
<@u.page>

    <link rel="stylesheet"
          href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:opsz,wght,FILL,GRAD@48,600,0,0">


    <form action="/personne/add" method="post" class="card colorBox">
        <fieldset>
            <legend>Inscription</legend>
            <label for="lastname">Nom : </label>
            <input name="lastname" id="lastname" type="text" required/>
            <span class="material-symbols-outlined"> person </span>
            <span class="last" id="lastnameSpan"></span>
            <label for="firstname">Prenom : </label>
            <input name="firstname" id="firstname" type="text" required/>
            <span class="material-symbols-outlined"> person </span>
            <span class="last" id="firstnameSpan"></span>
            <label for="username">Nom d'utilisateur : </label>
            <input name="username" id="username" type="text" required/>
            <span class="material-symbols-outlined" id="usernameIcon"> account_circle </span>
            <span class="last" id="usernameSpan"></span>
            <label for="userpwd">Mots de passe :
                <span class="material-symbols-outlined right" id="visibility-pwd">visibility</span></label>
            <input name="userpwd" id="userpwd" type="password" required/>
            <span class="material-symbols-outlined"> lock </span>
            <span class="last" id="userpwdSpan"></span>
            <span class="last" id="usertelSpan"></span>
            <label for="appartement">Appartement :</label>
            <select name="appartement" id="appartement">
                <#list appartements as appartement>
                    <option value="${appartement.getId()}">${appartement.getNom()}</option>
                </#list>
            </select>
            <input type="radio" id="status" name="status" value="0" checked >
            <label for="html">Locataire</label><br>
            <input type="radio" id="status" name="status" value="1">
            <label for="css">Proprietaire</label><br>
        </fieldset>
        <input type="submit" value="Inscrire" id="submitBtn" disabled/>
    </form>

    <script src="/js/inscription.js"></script>
</@u.page>