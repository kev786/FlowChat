# Cahier des Charges - FlowChat (Vision WhatsApp Étudiant)

## 1. Concept Central
FlowChat est un écosystème de communication pour étudiants. 
- **Côté Mobile** : Une application de chat instantané (style WhatsApp).
- **Côté Web** : Un portail d'administration et de diffusion d'informations académiques.

## 2. Fonctionnalités par Plateforme

### A. Application Mobile (Étudiants)
- **Authentification** : Email/Mot de passe.
- **Messagerie Privée** : Discussion directe entre deux étudiants.
- **Groupes de Discussion** : Création automatique ou manuelle de groupes par classe/promotion.
- **Réception d'Annonces** : Les cours et programmes publiés sur le Web arrivent sous forme de messages dans les groupes.

### B. Application Web (Administration/Enseignants)
- **Gestion du Flux** : Tableau de bord affichant le nombre d'étudiants connectés en temps réel.
- **Publication de Contenu** : Formulaire pour poster des programmes de cours, des horaires ou des annonces importantes.
- **Modération** : Possibilité de contrôler les accès et de gérer les groupes.

## 3. Parcours Utilisateur Typique

1. **L'enseignant** publie le programme de la semaine sur la version **Web**.
2. **Le système** génère automatiquement une notification et un message dans le **groupe de chat** de la classe sur **Mobile**.
3. **L'étudiant** reçoit l'alerte sur son téléphone, ouvre le chat, lit le programme et en discute avec ses camarades.

## 4. Schéma de Données Ciblé

### PostgreSQL (Structure & Admin)
- **Table `Utilisateurs`** : ID, Email, Password, Nom, Rôle (Étudiant, Professeur).
- **Table `Groupes`** : ID, Nom de la classe, Liste des membres.
- **Table `Annonces`** : ID, Titre, Contenu, Fichier joint, ID_Groupe cible.

### MongoDB (Messages & Temps Réel)
- **Collection `Messages`** : Contenu, ID_Expéditeur, ID_Cible (Groupe ou User), Date.
- **Collection `Presence`** : Logs des connexions/déconnexions pour le dashboard web.
