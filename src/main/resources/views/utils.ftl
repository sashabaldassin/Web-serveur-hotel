<!-- Page dans laquelle on inclue chaque page -->

<#macro page>
    <html lang="fr">

    <head>
        <title>Gestion de bien</title>
        <link rel="stylesheet" href="/css/style.css"/>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="https://unpkg.com/leaflet/dist/leaflet.css"/>
        <!-- Inclure Leaflet JavaScript -->
        <script src="https://unpkg.com/leaflet/dist/leaflet.js"></script>
        <meta charset="utf-8"/>
    </head>

    <body>
    <header>
        <a href="http://localhost:8081"><img src="../img/logoTitre.png" alt="Logo du site"/></a>
    </header>
    <nav>
        <ul>
            <li><a href="http://localhost:8081/account"><i class="material-icons">person</i></a></li>
            <li><a href="http://localhost:8081/locataire"><i class="material-icons">apartment</i></a></li>
            <li><a href="http://localhost:8081/proprietaire"><i class="material-icons">cottage</i></a></li>
            <#if admin>
                <li><a href="http://localhost:8081/statistique"><i class="material-icons">trending_up</i></a></li>
            </#if>
        </ul>
    </nav>

    <#-- ici est inséré le contenu du sous template -->
    <main>
    <#nested>
    </main>
    <footer>
        <span>&#169;<br><a href="http://localhost:8081/mention">Mentions Légales</a></span>
        <address>lucas.battaglia@etu.uca.fr<br>sasha.baldassin@etu.uca.fr</address>
    </footer>
    </body>

    </html>
</#macro>