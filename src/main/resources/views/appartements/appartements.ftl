<!--Fichier pour la gestion de tous les appartements -->

<#import "/utils.ftl" as u>
<@u.page>
    <a href="/immeuble/add">Ajouter un nouvel immeuble</a>
    <#assign ap = -1/>
    <#assign currentImmeuble = "">
    <ul>
    <#list appartements as appartement>
        <#if ap != appartement.getImmeuble().getId()>
            <#if ap != -1>
                </ul>
            </#if>
            <div class="appart">
            <h2>${appartement.immeuble.getNom()}</h2><br>
                <!--Redirection pour ajouter un appartement -->
            <p><a href="/appartement/add?id=${appartement.getImmeuble().getId()}">Ajouter un nouvel appartement</a><br></p>
            </div>
            <#assign ap = appartement.getImmeuble().getId()/>
            <ul>
        </#if>
        <li>
            <h3><a href="/appartement/${appartement.getId()}">Appartement n°${appartement.getNumero()}</a></h3>
            <#if admin == true>
                <!--Formulaire pour supprimer un appartement -->
                <form action="/appartement/delete" method="POST">
                    <input name="idAppart" id="idAppart" type="text" value="${appartement.getId()}" hidden>
                    <input type="submit" value="Supprimer"/>
                </form>
                <p><a href="/appartement/modif?id=${appartement.getImmeuble().getId()}">Modifier</a><br></p>
            </#if>
        </li>
    </#list>
    </ul>
</@u.page>
