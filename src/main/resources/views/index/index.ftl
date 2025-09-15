<!--Page affichant l'accueil du site -->

<#import "../utils.ftl" as u>

<@u.page>
  <div id="map"></div>
  <script>
    // Initialisation de la carte
    var map = L.map('map').setView([46.603354, 1.888334], 5); // Vue centrée sur la France

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: 'Map data &copy; <a href="https://www.openstreetmap.org/">OpenStreetMap</a> contributors',
      maxZoom: 18,
    }).addTo(map);


    var markers = [
      <#list immeubles as immeuble>
      {
        index: ${immeuble.getId()},
        coords: [${immeuble.getLatitude()?c}, ${immeuble.getLongitude()?c}],
        title: "${immeuble.getNom()?js_string}"
      },
      </#list>
    ];

    markers.forEach(marker => {
      L.marker(marker.coords).addTo(map).bindPopup(marker.title);
    });

  </script>

</@u.page>
