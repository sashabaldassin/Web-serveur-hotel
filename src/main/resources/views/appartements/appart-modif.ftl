<!-- Fichier pour modifier un appartement -->

<#import "/utils.ftl" as u>
<@u.page>
    <form action="/appart/modif" method="POST">
        <fieldset>
            <legend>Modification de l'appartement ${appart.getNom()} </legend>
            <label for="id"> </label>
            <input type="hidden" name="id" value="${appart.getId()}"/>
            <label for="idImmeuble"> </label>
            <input type="hidden" name="idImmeuble" value="${appart.getImmeuble().getId()}"/>
            <label for="etage">Étage : </label>
            <input name="etage" id="etage" value="${appart.getEtage()}" type="number" required/>
            <label for="numero">Numéro : </label>
            <input name="numero" id="numero" type="number" value="${appart.getNumero()}" required/>
            <label for="superficie">Superficie : </label>
            <input name="superficie" id="superficie" type="number" value="${appart.getSuperficie()}" required/>
        </fieldset>
        <input type="submit" value="Sauvegarder" id="submitBtn"/>
    </form>
</@u.page>