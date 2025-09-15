<!-- Page affichant les informations d'un utilisateur -->

<#import "/utils.ftl" as u>
<@u.page>
    <h2>Mon compte</h2>
    <div class="id">
        <strong><h3 style="display: inline;">Prénom :</h3></strong> ${personne.getPrenom()}
    </div>

    <div class="id">
        <strong><h3 style="display: inline;">Nom :</h3></strong> ${personne.getNom()}
    </div>

    <div class="id">
        <strong><h3 style="display: inline;">Pseudo :</h3></strong> ${personne.getPseudo()}
    </div>

    <div class="id">
        <strong><h3 style="display: inline;">Numéro de téléphone :</h3></strong> ${personne.getNumTel()}
    </div>

    <a href="/modification">Modifier mes Information personnelle</a>
    <a href="http://localhost:8081/deconexion">Se deconnecter</a>
</@u.page>