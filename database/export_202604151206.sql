INSERT INTO info_team04_schema.Client (adresse,email) VALUES
	 ('20 Ingram Street, Queens','peter.parker@dailybugle.com'),
	 ('569 Leaman Place, Brooklyn','steve.rogers@avengers.com'),
	 ('Royal Palace, Wakanda','tchalla@wakanda.gov'),
	 ('Palais d''Asgard','thor@asgard.realm'),
	 ('Sanctuary II','thanos@titan.gov'),
	 ('Asgard, donjon royal','loki@asgard.realm'),
	 ('Oscorp Tower','norman.osborn@oscorp.com'),
	 ('Serveur central Sokovia','ultron@ai.network'),
	 ('Laboratoire privé, New York','otto.octavius@researchlab.com'),
	 ('Triskelion, Washington D.C.','hq@shield.gov');
INSERT INTO info_team04_schema.Client (adresse,email) VALUES
	 ('Chemin de Traverse, Londres','ollivander@wands.uk'),
	 ('Chemin de Traverse, Londres','contact@chaudronbaveur.uk'),
	 ('Chemin de Traverse, Londres','contact@gringotts.bank'),
	 ('Usine de confiserie, Royaume-Uni','contact@bertiecrochue.sweets'),
	 ('Pré-au-Lard, Écosse','contact@honeydukes.sweets'),
	 ('Usine Nimbus, Royaume-Uni','info@nimbus-brooms.uk'),
	 ('0 rue du oui','pablo@oui'),
	 ('rouchouzerie','helene@entreprise.fr'),
	 ('En face du carouf city','otacos@enssat.fr'),
	 ('oui du oui','entrepise@entrepsrise.oui');
INSERT INTO info_team04_schema.Client (adresse,email) VALUES
	 ('rue de personne1','personne1@oui.fr'),
	 ('28 rue de l''Hiver','carol.sturka@gmail.fr'),
	 ('rue du lait, Albuquerque','milk@pro.us'),
	 ('test','ad@vr');
INSERT INTO info_team04_schema.Entreprise (raisonSociale) VALUES
	 ('Bertie Crochue - Dragées Surprises'),
	 ('Duke City Dairy'),
	 ('giraffe'),
	 ('Gringotts Wizarding Bank AA'),
	 ('Honeydukes'),
	 ('Le Chaudron Baveur'),
	 ('nan du nan'),
	 ('Nimbus Racing Brooms'),
	 ('Ollivanders Wand Shop'),
	 ('Otacos');
INSERT INTO info_team04_schema.Entreprise (raisonSociale) VALUES
	 ('PabloEntreprise2'),
	 ('S.H.I.E.L.D.');
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('mariage',5),
	 ('mode',5),
	 ('portrait',5),
	 ('paysage',7),
	 ('artistique',7),
	 ('sous-marin',7),
	 ('animaux',8),
	 ('paysage',8),
	 ('reportage',8),
	 ('animaux',9);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('paysage',9),
	 ('sport',9),
	 ('artistique',10),
	 ('paysage',10),
	 ('famille',10),
	 ('artistique',10),
	 ('sport',11),
	 ('reportage',11),
	 ('portrait',11),
	 ('animaux',11);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('sous-marin',13),
	 ('artistique',13),
	 ('célébrité',13),
	 ('reportage',14),
	 ('concert',14),
	 ('sous-marin',14),
	 ('artistique',15),
	 ('paysage',15),
	 ('fantastique',15),
	 ('mode',16);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('portrait',16),
	 ('célébrité',16),
	 ('animaux',16),
	 ('animaux',12),
	 ('célébrité',12),
	 ('mariage',12),
	 ('paysage',12),
	 ('reportage',12),
	 ('sport',12),
	 ('voyage',12);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('animaux',17),
	 ('artistique',17),
	 ('fantastique',17),
	 ('célébrité',21),
	 ('paysage',21),
	 ('sous-marin',21),
	 ('animaux',20),
	 ('artistique',20),
	 ('portrait',4),
	 ('reportage',4);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('voyage',4),
	 ('anniversaire',18),
	 ('concert',18),
	 ('famille',18),
	 ('immobilier',18),
	 ('célébrité',26),
	 ('paysage',26),
	 ('reportage',26),
	 ('célébrité',26),
	 ('paysage',26);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('reportage',26),
	 ('culinaire',3),
	 ('sous-marin',3),
	 ('animaux',35),
	 ('célébrité',36),
	 ('famille',36),
	 ('portrait',36),
	 ('reportage',36),
	 ('artistique',38),
	 ('culinaire',38);
INSERT INTO info_team04_schema.EstSpecialiste (specialite,photographe) VALUES
	 ('artistique',27);
INSERT INTO info_team04_schema.Personne (nom,prenom) VALUES
	 ('Parker','Peter'),
	 ('Rogers','Steve'),
	 ('T''Challa',' Test'),
	 ('Odinson','Thor'),
	 ('Thanos',''),
	 ('Laufeyson','Loki'),
	 ('Osborn','Norman'),
	 ('Ultron',''),
	 ('Octavius','Otto'),
	 ('sonne1','per');
INSERT INTO info_team04_schema.Personne (nom,prenom) VALUES
	 ('Carol','Sturka'),
	 ('nomtest','prenmtest');
INSERT INTO info_team04_schema.Photographe (nom,email,estActif) VALUES
	 ('Ratatouille','remy@parisgourmet.photo',1),
	 ('Aladdin','aladdin@agrabah.photo',1),
	 ('Cendrillon','cendrillon@royalstudio.fr',1),
	 ('Ariel','ariel@merstudio.ocean',0),
	 ('Baloo','baloo@junglephoto.org',1),
	 ('Simba','simba@pridelands.photo',1),
	 ('Elsa','elsa@arendelle.studio',0),
	 ('Mulan','mulan@imperialstudio.cn',1),
	 ('Robin des Bois','robin@forestshoots.uk',1),
	 ('Ursula','ursula@seawitch.photo',0);
INSERT INTO info_team04_schema.Photographe (nom,email,estActif) VALUES
	 ('Capitaine Crochet','hook@jollyroger.pirate',0),
	 ('Maléfique','malefique@forbiddenmountain.magic',0),
	 ('Cruella d''Enfer','cruella@furfashion.photo',1),
	 ('Shrek','shrek@marais.photo',1),
	 ('L''Âne','donkey@farfaraway.studio',0),
	 ('testPhotographe','testPhot@enssat.fr',1),
	 ('Alfred','alfred.hitchcock@gmail.com',0),
	 ('pablophoto','pablophoto@mail.fr',1),
	 ('pablophoto','pablophoto@mail.fr',1),
	 ('Euh','feur@gmail.com',1);
INSERT INTO info_team04_schema.Photographe (nom,email,estActif) VALUES
	 ('Quoi','quoi.feur@gmail.com',1),
	 ('Vallord','daniel.vallord@gmail.com',1);
INSERT INTO info_team04_schema.Seance (`date`,duree,lieu,status,prix,photographe,`type`,client) VALUES
	 ('2026-03-18 00:00:00',160,'Arendelle','TERMINEE',180.0,10,'artistique',12),
	 ('2026-06-01 15:00:00',400,'Asgard','PLANIFIEE',300.0,4,'reportage',7),
	 ('2026-04-22 00:00:00',120,'Queens','CONFIRMEE',200.0,20,'artistique',4),
	 ('2026-05-16 16:05:00',185,'Studio Fashion London','CONFIRMEE',350.0,16,'animaux',19),
	 ('2026-09-14 00:00:00',120,'Marais du Wakanda','PLANIFIEE',140.0,17,'paysage',6),
	 ('2026-10-03 00:00:00',60,'Far Far Away','TERMINEE',90.0,18,'anniversaire',13),
	 ('2026-05-10 16:05:00',20,'Poudlard','PLANIFIEE',0.0,17,'artistique',14);
INSERT INTO info_team04_schema.Specialite (nom) VALUES
	 ('animaux'),
	 ('anniversaire'),
	 ('artistique'),
	 ('célébrité'),
	 ('concert'),
	 ('culinaire'),
	 ('famille'),
	 ('fantastique'),
	 ('immobilier'),
	 ('mariage');
INSERT INTO info_team04_schema.Specialite (nom) VALUES
	 ('mode'),
	 ('paysage'),
	 ('portrait'),
	 ('reportage'),
	 ('sous-marin'),
	 ('sport'),
	 ('voyage');
