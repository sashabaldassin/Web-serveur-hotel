<!-- Page affichant les détails d'un syndicat -->
<#import "/utils.ftl" as u>
<@u.page>
    <div class="card">
        <h2>${syndicat.getNom()}</h2>
        <p>Mail : <a href="mailto:${syndicat.getAdresseMail()}">${syndicat.getAdresseMail()}</a></p>
        <p>Numéro de téléphone : ${syndicat.getNumTel()} </p>
        <p>Référent(e) : ${syndicat.getReferent().getNom()} ${syndicat.getReferent().getPrenom()} </p>
    </div>
</@u.page>