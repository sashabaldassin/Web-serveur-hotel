<!-- Fichier pour ajouter un syndicat -->

<#import "/utils.ftl" as u>
<@u.page>
    <form action="/syndicat/add" method="POST">
        <fieldset>
            <legend>Créer un syndicat</legend>
            <label for="nom">Nom : </label>
            <input name="nom" id="nom" type="text" required/>
            <label for="adresse">Adresse Mail: </label>
            <input name="adresse" id="adresse" type="text" required/>
            <label for="num">Numéro de téléphone : </label>
            <input name="num" id="num" type="number" required/>
            <label for="referent">Référent :</label>
            <select name="referent" id="referent">
                <#list personnes as personne>
                    <option value="${personne.getId()}">${personne.getNom()}</option>
                </#list>
            </select>
        </fieldset>
        <input type="submit" value="Ajouter" id="submitBtn"/>
    </form>
</@u.page>