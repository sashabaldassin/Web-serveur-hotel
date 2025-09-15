/*********************** Formulaire de connexion *******************************/

// Ajoute un écouteur d'événement au chargement du document
document.addEventListener("DOMContentLoaded", function () {
    // Récupère le formulaire de connexion par son identifiant
    const form = document.getElementById("connexion");

    // Vérifie si le formulaire existe
    if (form !== null) {
        // Récupère l'élément HTML pour afficher les messages de connexion
        const messageLog = document.getElementById("messageLog");

        // Écoute l'événement de soumission de formulaire
        form.addEventListener("submit", function (event) {
            event.preventDefault(); // Empêche l'envoi du formulaire par défaut

            // Récupère les valeurs des champs d'entrée pour le nom d'utilisateur et le mot de passe
            const username = document.getElementById("username").value;
            const password = document.getElementById("userpwd").value;
            const ref = document.getElementById("ref").value;


            // Crée un nouvel objet XMLHttpRequest pour effectuer une requête asynchrone
            const xhr = new XMLHttpRequest();

            // Définit une fonction de rappel qui sera appelée chaque fois que l'état de la requête change
            xhr.onreadystatechange = function () {
                // Vérifie si la requête est terminée
                if (xhr.readyState === XMLHttpRequest.DONE) {
                    // Vérifie si la réponse du serveur est une redirection (statut HTTP 3xx)
                    if (xhr.status >= 300 && xhr.status < 400) {
                        // Récupère l'en-tête Location qui contient l'URL de redirection
                        var redirectUrl = xhr.getResponseHeader("Location");

                        // Redirige automatiquement la page vers l'URL spécifiée
                        window.location.href = redirectUrl;
                    } else if (xhr.status === 200) {
                        // La réponse est réussie (statut HTTP 200)
                        const response = xhr.responseText;

                        // Vérifie le contenu de la réponse pour afficher un message approprié
                        if (response.includes("Erreur de mots de passe ou d'identifiant")) {
                            // Affiche un message d'erreur si les informations d'identification sont invalides
                            messageLog.className = 'erreur';
                            messageLog.textContent = response;
                        }
                        else
                        {
                            var adresse = xhr.responseURL;
                            window.location.href = adresse;
                        }

                    } else {
                        // Affiche une alerte en cas d'erreur de requête HTTP
                        alert("Une erreur s'est produite lors de la requête.");
                    }
                }
            };

            // Initialise la requête avec la méthode POST et l'URL de destination
            xhr.open("POST", "/connection", true);

            // Définit l'en-tête de la requête pour spécifier le type de contenu
            xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");

            // Envoie la requête avec les données d'identification encodées en URL
            xhr.send("username=" + encodeURIComponent(username) + "&userpwd=" + encodeURIComponent(password) + "&ref=" + encodeURIComponent(ref));
        });
    }
});


// Gestion de la visibilité du mot de passe
var spanVisibility = document.getElementById("visibility-pwd");
if (spanVisibility !== null) {
    spanVisibility.addEventListener("click", function () {
        var inputpwd = document.getElementById("userpwd");
        if (inputpwd.type === "password") {
            spanVisibility.textContent = "visibility_off"; // Changement de l'icône pour masquer le mot de passe
            document.getElementById("userpwd").type = "text"; // Changement du type d'entrée pour afficher le mot de passe
        } else {
            spanVisibility.textContent = "visibility"; // Changement de l'icône pour afficher le mot de passe
            document.getElementById("userpwd").type = "password"; // Changement du type d'entrée pour masquer le mot de passe
        }
    });

    document.getElementById("userpwd").type = "password"; // Par défaut, le type d'entrée est 'password'
    spanVisibility.textContent = "visibility"; // Par défaut, l'icône est 'visibility'
}