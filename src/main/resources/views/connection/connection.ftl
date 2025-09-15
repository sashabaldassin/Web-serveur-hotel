<#import "/utils.ftl" as u>
<@u.page>
    <div id="messageLog"></div>
    <!-- Formulaire de connexion -->
    <form action="/connection" method="post" id="connexion">
        <fieldset>
            <legend>Connexion</legend>
            <input name="ref" id="ref" type="text" value="${ref}" hidden/>
            <!-- Champ nom d'utilisateur -->
            <label for="username">Nom d'utilisateur : </label>
            <input name="username" id="username" type="text" required/>
            <!-- Champ mots de passe -->
            <label for="userpwd">Mot de passe : <span class="material-icons petit" id="visibility-pwd">visibility</span></label>
            <input name="userpwd" id="userpwd" type="password" required/>
        </fieldset>
        <!-- Bouton de soumission -->
        <input type="submit" value="Connexion">
    </form>
    <script src="/js/form.js"></script>
</@u.page>