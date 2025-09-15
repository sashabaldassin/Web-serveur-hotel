<!-- Fichier pour ajouter un immeuble -->

<#import "/utils.ftl" as u>
<@u.page>
    <form action="/immeuble/add" method="POST">
        <fieldset>
            <legend>Créer un immeuble</legend>
            <label for="nom">Nom : </label>
            <input name="nom" id="nom" type="text" required/>
            <label for="adresse">Adresse : </label>
            <input name="adresse" id="adresse" type="text" required/>
            <label for="longitude">Longitude : </label>
            <input name="longitude" id="longitude" type="number" required/>
            <label for="latitude">Latitude :</label>
            <input name="latitude" id="latitude" type="number" required/>
            <label for="syndicat">Syndicat :</label>
            <select name="syndicat" id="syndicat">
                <#list syndicats as syndicat>
                    <option value="${syndicat.getId()}">${syndicat.getNom()}</option>
                </#list>
            </select>
        </fieldset>
        <fieldset>
            <legend>Créer un appartement</legend>
            <label for="etage">Étage : </label>
            <input name="etage" id="etage" type="number" required/>
            <label for="numero">Numéro : </label>
            <input name="numero" id="numero" type="number" required/>
            <label for="superficie">Superficie : </label>
            <input name="superficie" id="superficie" type="number" required/>
        </fieldset>
        <input type="submit" value="Ajouter" id="submitBtn"/>
    </form>
</@u.page>