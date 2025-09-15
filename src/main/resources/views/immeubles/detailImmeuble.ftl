<#import "/utils.ftl" as u>
<@u.page>
    <div class="card">
        <h2>${immeuble.getNom()}</h2>
        <p> Situé au ${immeuble.getAdresse()} <br><br>Latitude: ${immeuble.getLatitude()}<br>Longitude: ${immeuble.getSyndicat().getId()}</p>

        Syndicat : <a href="http://localhost:8081/syndicat/${immeuble.getSyndicat().getId()}">${immeuble.getSyndicat().getNom()}</a>

        <#if admin == true>
            <form action="/immeuble/delete" method="POST">
                <input name="idImmeuble" id="idImmeuble" type="text" value="${immeuble.getId()}" hidden>
                <input type="hidden" name="idImmeuble" value="${immeuble.getId()}">
                <input type="submit" value="Supprimer"/>
            </form>
        </#if>


    </div>

</@u.page>