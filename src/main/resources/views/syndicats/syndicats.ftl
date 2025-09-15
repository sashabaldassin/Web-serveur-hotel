<!--Page affichant tous les syndicats -->

<#import "/utils.ftl" as u>
<@u.page>
    <a href="/syndicat/add">Ajouter un nouveau syndicat</a>

    <ul>
        <#list syndicats as syndicat>
            <li>
                <h2>
                    ${syndicat.getNom()}
                </h2>
                <!--Se diriger vers les détails -->
                <p><a href="http://localhost:8081/syndicat/${syndicat.getId()}"> Détails</a></p>
                <!--Formulaire pour supprimer un syndicat -->
                    <p><form action="/syndicat/delete" method="POST">
                    <input name="idSyndic" id="idSyndic" type="text" value="${syndicat.getId()}" hidden>
                    <input type="hidden" name="idSyndic" value="${syndicat.getId()}">
                    <input type="submit" value="Supprimer"/>
                </form> </p>
                <!--Se diriger sur la modification d'un syndicat -->
                <p>
                    <a href="http://localhost:8081/syndicat/modif?id=${syndicat.getId()}">Modifier le syndicat</a>
                </p>



            </li>
        </#list>
    </ul>
</@u.page>