<!--Page affichant le formulaire pour modifier un syndicat -->

<#import "/utils.ftl" as u>
<@u.page>
    <h2>Modification du syndicat ${syndicat.getNom()}</h2>
    <form action="/syndicat/modification" method="POST">
        <fieldset>
            <label for="id"> id </label>
            <input type="hidden" name="id" value="${syndicat.getId()}"/>
            <!--On a besoin de récupérer l'identifiant -->
            <label for="nom"> Nom </label>
            <input type="text" name="nom" value="${syndicat.getNom()}"/>
            <label for="mail"> Mail </label>
            <input type="text" name="mail" value="${syndicat.getAdresseMail()}" />

        <label for="referent">Référent :</label>
        <select name="referent" id="referent">
            <#list personnes as personne>
                <option value="${personne.getId()}">${personne.getNom()}</option>
            </#list>
        </select>
            <label for="numero"> Numéro de téléphone </label>
            <input type="text" name="numero" value="${syndicat.getNumTel()}"/>
            <input type="submit" value="Sauvegarder" />
            </fieldset>
    </form>

</@u.page>


