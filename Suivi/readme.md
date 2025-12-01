Ce fichier contient et contiendra des remarques de suivi sur votre
projet tant sur la modélisation que sur la programmation. Un nouveau
suivi est indiqué par une nouvelle section datée.

Certaines remarques demandent des actions de votre part, vous les
repérerez par une case à cocher.

- []  Action (à réaliser) 

Merci de nous indiquer que vous avez pris en compte la remarque en
cochant la case. N'hésitez pas à écrire dans ce fichier et à nous
exposer votre point de vue.

- [x] Action (réalisée)
    - RÉPONSE et éventuelles remarques de votre part, 


# Suivi du dim. 21 sept. 2025 22:54:50
Denisse Munante
- Rien à commenter !

# Suivi du dim. 29 sept. 2025 09:56:00
Walid Bennaceur
- Rien à commenter !

# Suivi du lun. 06 oct. 2025 09:43:17
Walid Bennaceur
- [ ] Liaison acteurs – cas d’utilisation : Il n’y a qu’un seul lien entre chaque acteur et une boîte englobante regroupant plusieurs UC. En UML, chaque acteur doit être relié directement aux cas d’utilisation qu’il déclenche, pas au rectangle.  
- [ ] Lien entre acteurs:  En UML, pour la généralisation entre acteurs, il faut utiliser une flèche pleine pointant vers l’acteur parent. Vérifiez le sens : ici, **Employé non permanent** et **Employé permanent** devraient hériter de **Employé**.
- [ ] **Priorités** : elles ne sont pas indiquées (haute / moyenne / basse), alors que cela est attendu dans le TP.
- [ ] Dans le rapport la liste des préconditions, postconditions et tables de décision n’est pas remplie.  
- [ ] Concenrnant le diagramme de class, la classe `BiLOCAL` est isolée en haut sans attributs ni associations. 
- [ ] Dans l'association `Bureau` – `Place`, la composition est correcte (`contient`), mais vous pouvez ajouter une multiplicité maximale explicite (ex. `1..6`) pour les places, en lien avec les règles métier vues précédemment.


# Suivi du lun. 20 oct. 2025 09:18:15
Walid Bennaceur
Rien à commenter !



# Suivi du jeu. 20 nov. 2025 10:43:03
Denisse Munante
- [] Cochez les remarques que vous avez travaillé.
- Selon votre fichier *modelisation.pdf* le projet est très en retard. Si vous avez oublié de mettre à jour des diagrammes, il faut les ajouter. 
- Diagramme de cas d'utilisation 
	+ [] l'administrateur est un acteur spécialisé d'*employé*, non ?
	+ [] il manque modifier *employé*, non ?
	+ [] idem pour retirer *bureau*, non ?
	+ [] *consulter la disponibilité des places* correspond à un cas d'utilisation ou à une étape d'autre cas d'utilisation, p.ex "réserver une place de passage" ? Si cela est une étape il faut l'effacer du diagramme.
	+ [] les employés non-permanents peuvent aussi réserver une place fixe non ?	 
- Pré / post conditions
	+ [] à compléter pour quatre cas d'utilisation de priorité haute.
- Test de validation
	+ Ajouter un employé non permanent
		* [] il manque la validation "employé avec cet identifiant inexistant", non ?
		* [] le nombre de jeux de test pour le test 8 est 5, non ?
		* [] il manque deux numéros de test à la table, non ? (regardez l'exemple donné : ajoutez la condition manquante à *F* et la validation de tous les conditions à *T*)
	+ Réserver une place fixe
		* [] à quoi correspond *utilisateur connecté* ? On ne gère pas les connexions d'utilisateurs. 
		* [] pour exécuter ce cas d'utilisation, nous avons besoin de l'identifiant de l'employé concerné et l'identifiant du bureau où se trouvera la place fixe disponible à être réservée.
	+ Rendre bureau
		* [] cela fait partie de sprint2 alors cela ne rentrera pas dans l'évaluation de sprint1.
- Liste de classes
	* Employé 
		- [] à partir de *Fonction* vous pouvez récupérer le type d'occupant. Il y a eu une correction : dans le diagramme de classes fourni,  l'énumération *Fonction* a l'opération *getTypeFonction()*, cela doit changer à *getTypeOccupant() : TypeOccupant*
	* Affectation  
		- [] date de début et date de fin, non ?
		- [] pourquoi un identifiant est nécessaire ? 
+ Diagramme de classes
	* [] *Bureau* est composé d'un ensemble de *places*, non ? (Association composition entre *Bureau* et *Place*)
	* [] *Site*, *Bureau* et *Employé* appartiennent à la façade (BiLOCAL), non ? (Association agrégation ou composition entre la façade et ces classes)
	* [] Multiplicité entre *Site* et *Bureau* : 1 -- * (un site à plusieurs bureaux, non ?)
	* [] Multiplicité entre *Bureau* et *Place* : 1 -- 1..6 (un bureau peut avoir entre 1 à 6 places, non ?)
	* [] l'affectation fonctionne bien pour les réservations de places de passage mais non pour les places fixes, comment résoudre ce problème ? cela pourrait aider de passer par la spécialisation de la classe *place* ?
- Diagramme de séquences 
	+ [] à compléter
+ Fiche de classes
	* [] à compléter
+ Diagramme de machine à états
	* [] à compléter.
- Test unitaires
    + [] à compléter.
- Code 
	+ [] aucune classe ajoutée. À compléter.

---
