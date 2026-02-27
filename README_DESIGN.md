# Cahier des Charges - UX/UI Design : FlowChat

**FlowChat** est une plateforme de communication hybride pensée pour le milieu académique (écoles, universités, centres de formation). Elle combine la simplicité d'une application de messagerie mobile (style WhatsApp/Telegram) pour les étudiants, et la puissance d'un portail Web d'administration et de diffusion pour l'administration et les enseignants.

Ce document résume toutes les fonctionnalités attendues pour guider le travail de conception UI/UX.

---

## 👥 Profils Utilisateurs (Rôles)

1. **L'Étudiant (Mobile principalement)** : Discute avec ses camarades, consulte les annonces de l'école et gère son profil.
2. **L'Enseignant (Mobile & Web)** : Peut discuter avec les étudiants, mais utilise surtout la version Web pour publier des cours ou des annonces dans les groupes de ses classes.
3. **L'Administrateur (Web uniquement)** : Valide les inscriptions des enseignants, modère les groupes, et a une vue globale sur les statistiques de l'application.

---

## 📱 Partie 1 : L'Application Mobile (iOS & Android)
*Style attendu : Fluide, moderne, inspiré des standards actuels de messagerie (WhatsApp, Telegram, iMessage) avec une touche "Éducation/Productivité".*

### 1. Onboarding & Authentification
*   **Écrans de bienvenue (Splash/Onboarding)** : Explication rapide du concept FlowChat.
*   **Création de compte** : Informations de base (Nom, Prénom, Email, Mot de passe). Choix du statut (Étudiant ou Enseignant).
*   **Connexion** : Email / Mot de passe.
*   **Mot de passe oublié** : Saisie de l'email, écran pour entrer le code/token reçu, et création du nouveau mot de passe.
*   **Validation des comptes (Attente)** : Si l'utilisateur est un Professeur, il voit un écran "En attente de validation par l'administration" après inscription.

### 2. Écran Principal (Liste des Chats)
*   **Barre de recherche** : Pour trouver un contact, un groupe ou un message précis.
*   **Liste des conversations** : Chats individuels et Groupes mélangés, triés par date du dernier message.
*   **Indicateurs** : Messages non lus (pastille numérotée), statut en ligne, "en train d'écrire...".
*   **Bouton d'action (FAB)** : Pour démarrer une nouvelle conversation ou créer un groupe (limité selon droits).

### 3. Écran de Conversation (Le Chat)
*   **Interface de messagerie classique** : Bulles de discussion (les nôtres à droite, les autres à gauche).
*   **Types de messages** : Texte brut, mais surtout un **rendu visuel spécifique pour les "Annonces Officielles"** (ex: un cours, un planning) envoyées depuis le portail Web (elles doivent se démarquer visuellement des messages normaux).
*   **Zone de saisie** : Champ de texte, bouton d'envoi, icône pour joindre un fichier/photo.
*   **En-tête** : Nom du contact/groupe, photo de profil, statut (En ligne, Vu à...).

### 4. Profil Utilisateur & Réglages
*   **Mon Profil** : Modification de la photo de profil, de la Bio/Statut, et des informations personnelles.
*   **Profil d'un Contact** : Visualiser les infos d'un autre étudiant/prof, voir les groupes en commun, bouton pour envoyer un message.
*   **Paramètres** : Gestion des notifications, mode sombre/clair, déconnexion.

---

## 💻 Partie 2 : Le Portail Web (Dashboard Admin / Enseignants)
*Style attendu : Propre, dashboard B2B, orienté productivité et lecture d'informations type SaaS.*

### 1. Authentification Web
*   **Connexion** : Écran de connexion épuré (réservé aux Professeurs et Admins).

### 2. Tableau de Bord (Dashboard)
*   Vue globale avec des **statistiques clés** : Nombre d'étudiants inscrits, nombre de messages échangés aujourd'hui, utilisateurs actifs en temps réel.
*   Graphiques d'activité simples.

### 3. Gestion des Annonces (Le "Board") - *Fonctionnalité Clé*
*   **Création d'annonce** : Un formulaire type éditeur de texte (Titre, Contenu riche, Ajout de pièces jointes/PDF).
*   **Ciblage** : Sélection du ou des groupes (ex: "Classe de Terminale S", "Tous les étudiants") qui recevront cette annonce *directement sous forme de message* dans leur application mobile.
*   **Historique** : Liste de toutes les annonces envoyées avec leur statut et la date.

### 4. Gestion des Utilisateurs (Modération)
*   **Validation des comptes (Pour l'Admin)** : Liste des comptes "Professeurs" fraîchement inscrits. Boutons "Approuver" ou "Refuser".
*   **Annuaire** : Liste de tous les étudiants et enseignants, possibilité de filtrer, chercher, ou bloquer un profil.

### 5. Gestion des Groupes
*   Interface pour créer manuellement des Groupes (ex: par classe ou module).
*   Possibilité d'ajouter ou de retirer des étudiants des groupes existants.

---

## 🎯 Consignes pour le Designer (Stich)

*   **Identité Visuelle** : À définir (libre cours à la créativité), mais garder à l'esprit que la cible est jeune (étudiants) tout en devant rester professionnelle (enseignants).
*   **Mode Sombre (Dark Mode)** : Indispensable pour l'application mobile.
*   **Micro-interactions** : Penser aux états vides (aucun message, recherche sans résultat), aux écrans de chargement, et aux interactions de swiping (balayage pour répondre à un message).
*   La difficulté consistera à différencier visuellement une conversation "Privée" d'un "Groupe Scolaire", et surtout à designer les **Cartes d'Annonce** (des messages spéciaux plus grands, reçus dans le chat) envoyées depuis le web.
