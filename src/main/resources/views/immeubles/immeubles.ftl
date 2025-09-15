<!--Fichier contenant les informations d'un immeuble -->

<#import "/utils.ftl" as u>
<@u.page>
    <ul>
        <#list immeubles as immeuble>
            <li>
                <h2><a href="http://localhost:8081/immeuble/${immeuble.getId()}"> ${immeuble.getNom()} </a></h2>
                <p>${immeuble.getAdresse()}</p>
                <a href="http://localhost:8081/appartements/${immeuble.getId()}">Liste appartements</a>
            </li>
        </#list>
    </ul>

</@u.page>