// Sélection de tous les champs du formulaire d'inscription
var inputs = document.querySelectorAll('.card input');

/**
 * Fonction appelée lors de la saisie dans les champs du formulaire d'inscription.
 * Déclenche la validation du formulaire à chaque modification.
 */
inputs.forEach(function (input) {
    input.addEventListener('input', function () {
        validateForm(); // Appel de la fonction de validation du formulaire
    });
});

/**
 * Valide la date de naissance au format JJ/MM/AAAA.
 *
 * @param {string} dateString - La date à valider.
 * @returns {boolean} - true si la date est valide, sinon false.
 */
function isValidDate(dateString) {
    // Regex pour le format de la date
    var regEx = /^\d{2}\/\d{2}\/\d{4}$/;
    if (!dateString.match(regEx)) return false;

    // Extraction du jour, du mois et de l'année
    var parts = dateString.split('/');
    var day = parseInt(parts[0], 10);
    var month = parseInt(parts[1], 10) - 1;
    var year = parseInt(parts[2], 10);

    // Création d'un objet Date et vérification de sa validité
    var date = new Date(year, month, day);
    return date.getFullYear() === year && date.getMonth() === month && date.getDate() === day;
}
/**
 * Vérifie la validité du mot de passe en fonction des critères définis.
 *
 * @param {string} password - Le mot de passe à valider.
 * @returns {boolean} - true si le mot de passe est valide, sinon false.
 */
function isValidPassword(password) {
    // Regex pour le format du mot de passe
    var regEx = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[-_;:!?./*&$]).{12,}$/;
    return regEx.test(password);
}

/**
 * Valide tous les champs du formulaire et affiche les messages d'erreur appropriés.
 *
 * @returns {boolean} - true si tous les champs du formulaire sont valides, sinon false.
 */
function validateForm() {
    // Récupération des valeurs des champs du formulaire
    var nom = document.getElementById('lastname').value;
    var prenom = document.getElementById('firstname').value;
    var username = document.getElementById('username').value;
    var password = document.getElementById('userpwd').value;

    // Booléen pour indiquer si le formulaire est valide
    var isValid = true;

    // Validation du nom
    var lastnameSpan = document.getElementById('lastnameSpan');
    if (nom.trim() === '') {
        isValid = false; // Le champ est vide, donc le formulaire n'est pas valide
        lastnameSpan.textContent = "Ce champ ne peut être vide"; // Affichage d'un message d'erreur
    } else {
        lastnameSpan.textContent = ""; // Effacement du message d'erreur
    }

    // Validation du prénom
    var firstnameSpan = document.getElementById('firstnameSpan');
    if (prenom.trim() === '') {
        isValid = false; // Le champ est vide, donc le formulaire n'est pas valide
        firstnameSpan.textContent = "Ce champ ne peut être vide"; // Affichage d'un message d'erreur
    } else {
        firstnameSpan.textContent = ""; // Effacement du message d'erreur
    }

    // Validation du nom d'utilisateur
    var usernameSpan = document.getElementById('usernameSpan');
    if (username.trim().length < 6) {
        isValid = false; // Le nom d'utilisateur est trop court, donc le formulaire n'est pas valide
        usernameSpan.textContent = "Minimum 6 caractères"; // Affichage d'un message d'erreur
    } else {
        usernameSpan.textContent = ""; // Effacement du message d'erreur
    }

    // Validation du mot de passe
    var userpwdSpan = document.getElementById('userpwdSpan');
    if (!isValidPassword(password)) {
        isValid = false; // Le mot de passe ne respecte pas les critères, donc le formulaire n'est pas valide
        userpwdSpan.textContent = "Doit contenir au moins 12 caractères avec au moins une majuscule, une minuscule, un chiffre et l'un des caractères spéciaux suivants (_-;:!?./*&$)"; // Affichage d'un message d'erreur
    } else {
        userpwdSpan.textContent = ""; // Effacement du message d'erreur
    }

    // Activation ou désactivation du bouton de soumission en fonction de la validité du formulaire
    document.getElementById('submitBtn').disabled = !isValid;

    return isValid; // Renvoi du statut de validation du formulaire
}

/*************************** Visibilité du Mot de passe ***************************/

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
