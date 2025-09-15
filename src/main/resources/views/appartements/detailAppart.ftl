<#import "/utils.ftl" as u>
    <@u.page>
        <h2>${appartement.numero} ${appartement.getImmeuble().getNom()} ${appartement.getId()}</h2>

        <p>Etage : ${appartement.etage}</p>
        <p>Superficie : ${appartement.superficie}</p>

        Proprietaire :
        <ul>
            <#list proprietaires as proprio>
                <li>${proprio.nom} ${proprio.prenom}</li>
            </#list>
        </ul>

        Locataire :

            <#list locataires as locataire>
                <ul>
                    <li>${locataire.getNom()} ${locataire.getPrenom()}</li>
                    <form action="/appart/delete" method="POST">
                        <input name="idAppart" id="idAppart" type="text" value="${appartement.getId()}" hidden>
                        <input name="idPersonne" id="idPersonne" type="text" value="${locataire.getId()}" hidden>
                        <input type="submit" value="Rompre le bail"/>
                    </form>

                </ul>
            </#list>


    </@u.page>