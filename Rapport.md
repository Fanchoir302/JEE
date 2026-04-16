# Rapport

Rajouter un trigger pour la spec : "Une séance ne peut être terminée que si sa date est passée." ? pour annuler toutes les seances passees chaque jour / heure

Tous les fonctions lister qui listent des clients vont dire 'a cette personne est du type client ou entreprise mais on est du type personne ou entreprise'

dans editer client : on a le choix entre etre un type client ou etre un type entreprise mais le type client n'existe pas, t'es soit une personne soit une entreprise + si tu veux modifier un compte client, que tu pense que c'est une personne mais qu'en fait c'etait une entreprise, il te dit "ah oui oui ttq modifié avec succes" mais ya rien qui est modifié vu que c'etait pas le bon type de client


dans editer seance, on a le  choix de cahnger le photographe pour la seance avec tous les photogrpahes de la bdd, ca serait bien d'afficher que ceux qui sont actifs (noramleemnt ca se fait sans trop de difficultés, regarder creer_seance pour voir comment c'est fait)

pour creer un photographe quand tu appuie sur le bouton pour creer le photographe ca marche effectivement dans la base de données mais l'utilistauer n'a aucun retour de ce qui ets fait, tu restes sur la meme page avec toujours  les champs remplis ducoup ca donne tres envie de recliquer sur le bouton pour recreer une nouvelle fois exactement le meme photographe
-> ce qui pose probleme ! ex : j'ai créé 2 fois le photographhe pablophoto : dans la table photographe j'ai bien 2 lignes avec des ID differents mais dans la table EstSPecialiste, les spécialité sont en double !
En effet, dans PhotographeDAO, apres avoir ajouté le photographen on fait : "SELECT id FROM Photographe WHERE nom = ? AND email = ?"; pour pouvoir recuperer l'ID du photographe qui vient d'etre créé et ajouter les specialités en consequences mais ce select renvoie l'ID de la 1e occurence du photographe et donc ajoute des specialités au "mauvais" photographe
-> si je veux reserver une seance avec pabloPhoto (le 2e du nom) bah il n'a pas de specialités

Pour la coherence entre les differents editer, effectivement parfois ya la liste des trucs a modifer au dessus ou parfois en dessous du formulaire pour modifier

pour les ecrans noirs une fois qu'on a envoye un formulaire on en a deja parle c good

dans creer seance, ca serait mieux de d'abord choisir le type de seance voulue et ensuite choisir le photographe (actif) en consequence

dans modifer seance on peut choisir un photographe qui est inactif (meme si ya une garde qui dit "ah mais le photographe est inactif faut changer") pour notre seance et d'un point de vue purement logique, ca me parait etrange de pouvoir changer le client qui est associé a la seance, en mode c'est toujours le meme client qui demande la seance normalement, c'est bizarre si moi (client ayant reserve) je dis 'ah bah maintenat la seance elle est pour ce client random qui a rien demandé