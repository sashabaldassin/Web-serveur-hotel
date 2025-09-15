<#import "/utils.ftl" as u>
<@u.page>

    <h2>Listes</h2>
    <ul>
        <li><a href="/liste/personne">Personne</a></li>
        <li><a href="/liste/appartement">Appartement</a></li>
        <li><a href="/liste/syndicat">Syndicat</a></li>
    </ul>

    <h2>Statistiques</h2>
    <h3>Statistiques Générales</h3>
    <p>Le Parc Immobilier est rempli à ${louer}%</p>


    <h3>Statistiques par immeuble</h3>
    <ul>
        <#list immeubles as immeuble>
            <li>
                <h2><a href="http://localhost:8081/immeuble/${immeuble.getId()}"> ${immeuble.getNom()} </a></h2>
                <p>${immeuble.getAdresse()}</p>
                <p>Loué a ${statImmeuble[immeuble.getId()?string]?string["0.##"]}%</p>
                <p><a href="http://localhost:8081/liste/appartements/${immeuble.getId()}">Liste appartements</a></p>

                <#if admin == true>
                    <p><form action="/immeuble/delete" method="POST">
                        <input name="idImmeuble" id="idImmeuble" type="text" value="${immeuble.getId()}" hidden>
                        <input type="hidden" name="idImmeuble" value="${immeuble.getId()}">
                        <input type="submit" value="Supprimer"/>
                    </form></p>

                    <p>
                        <a href="http://localhost:8081/immeuble/modif?id=${immeuble.getId()}">Modifier</a>
                    </p>

                </#if>
            </li>
        </#list>
    </ul>

</@u.page>