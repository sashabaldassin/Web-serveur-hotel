<!-- Fichier pour modifier un immeuble -->

<#import "/utils.ftl" as u>
<@u.page>
    <form action="/immeuble/modif" method="POST">
        <fieldset>
            <legend>Modification de l'immeuble ${immeuble.getNom()}</legend>
            <label for="id"> id </label>
            <input type="hidden" name="id" value="${immeuble.getId()}"/>
            <label for="nom">Nom : </label>
            <input name="nom" id="nom" type="text" value="${immeuble.getNom()}" required/>
            <label for="adresse">Adresse : </label>
            <input name="adresse" id="adresse" type="text" value="${immeuble.getAdresse()}" required/>
            <label for="longitude">Longitude : </label>
            <input name="longitude" id="longitude" type="number" value="${immeuble.getLongitude()}" step="0.00000001"required/>
            <label for="latitude">Latitude :</label>
            <input name="latitude" id="latitude" type="number" value="${immeuble.getLatitude()}"  step="0.000000001"required/>
            <label for="syndicat">Syndicat :</label>
            <select name="syndicat" id="syndicat">
                <option value="${immeuble.syndicat.id}" selected>${immeuble.syndicat.nom}</option>
                <#list syndicats as syndicat>
                    <#if syndicat.getId() != immeuble.syndicat.id>
                        <option value="${syndicat.getId()}">${syndicat.getNom()}</option>
                    </#if>
                </#list>
            </select>
        </fieldset>
        <input type="submit" value="Ajouter" id="submitBtn"/>
    </form>
</@u.page>