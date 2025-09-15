<!-- Fichier pour ajouter un appartement -->

<#import "/utils.ftl" as u>
<@u.page>
    <form action="/appart/add" method="POST">
        <fieldset>
            <legend>Créer un appartement</legend>
            <label for="id"> </label>
            <input type="hidden" name="id" value="${id}"/>
            <!--On a besoin de récupérer l'identifiant -->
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