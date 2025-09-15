<!--Page affichant la liste des personnes -->

<#import "/utils.ftl" as u>
<@u.page>

    <a href="/personne/add">Ajouter un nouvel utilisateur</a>

    <ul>
        <#list personnes as personne>
            <li>
                <h2>${personne.getPseudo()}</h2>
                <h3>${personne.getNom()} ${personne.getPrenom()}</h3>
                <p>${personne.getNumTel()}</p>
                <!--Formulaire poue supprimer une personne -->
                <form action="/personne/delete" method="POST">
                    <input name="personne" id="personne" type="number" value="${personne.getId()}" hidden>
                    <input type="submit" value="Supprimer"/>
                </form>
                <p><a href="/personne/modif?id=${personne.getId()}">Modifier</a><br></p>
            </li>
        </#list>
    </ul>

</@u.page>