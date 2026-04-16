-- info_team04_schema.Specialite definition

CREATE TABLE `Specialite` (
  `nom` varchar(100) NOT NULL,
  PRIMARY KEY (`nom`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.Photographe definition

CREATE TABLE `Photographe` (
  `nom` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `estActif` tinyint(1) NOT NULL DEFAULT '1',
  `id` int NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.Client definition

CREATE TABLE `Client` (
  `id` int NOT NULL AUTO_INCREMENT,
  `adresse` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.Seance definition

CREATE TABLE `Seance` (
  `date` datetime DEFAULT NULL,
  `duree` int DEFAULT NULL,
  `lieu` varchar(100) NOT NULL,
  `status` enum('PLANIFIEE','CONFIRMEE','TERMINEE','ANNULEE') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'PLANIFIEE',
  `prix` float NOT NULL,
  `photographe` int DEFAULT NULL,
  `type` varchar(100) DEFAULT NULL,
  `client` int DEFAULT NULL,
  KEY `Seance_Photographe_FK` (`photographe`),
  KEY `Seance_Specialite_FK` (`type`),
  KEY `Seance_Client_FK` (`client`),
  CONSTRAINT `Seance_Client_FK` FOREIGN KEY (`client`) REFERENCES `Client` (`id`),
  CONSTRAINT `Seance_Photographe_FK` FOREIGN KEY (`photographe`) REFERENCES `Photographe` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `Seance_Specialite_FK` FOREIGN KEY (`type`) REFERENCES `Specialite` (`nom`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.EstSpecialiste definition

CREATE TABLE `EstSpecialiste` (
  `specialite` varchar(100) DEFAULT NULL,
  `photographe` int DEFAULT NULL,
  KEY `EstSpecialiste_Specialite_FK` (`specialite`),
  KEY `EstSpecialiste_Photographe_FK` (`photographe`),
  CONSTRAINT `EstSpecialiste_Photographe_FK` FOREIGN KEY (`photographe`) REFERENCES `Photographe` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `EstSpecialiste_Specialite_FK` FOREIGN KEY (`specialite`) REFERENCES `Specialite` (`nom`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.Personne definition

CREATE TABLE `Personne` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `prenom` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `Personne_Client_FK` FOREIGN KEY (`id`) REFERENCES `Client` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


-- info_team04_schema.Entreprise definition

CREATE TABLE `Entreprise` (
  `id` int NOT NULL AUTO_INCREMENT,
  `raisonSociale` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `raisonSociale` (`raisonSociale`),
  CONSTRAINT `Entreprise_Client_FK` FOREIGN KEY (`id`) REFERENCES `Client` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;