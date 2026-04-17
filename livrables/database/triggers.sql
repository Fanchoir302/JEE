CREATE DEFINER=`info_team04`@`%` TRIGGER `check_seance_update` BEFORE UPDATE ON `Seance` FOR EACH ROW BEGIN

  -- 1. Bloquer toute modification si TERMINEE ou ANNULEE
  IF OLD.status IN ('TERMINEE', 'ANNULEE') THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Impossible de modifier une séance terminée ou annulée';
  END IF;

  -- 2. Vérifier les transitions de statut

  -- Depuis PLANNIFIEE
  IF OLD.status = 'PLANNIFIEE' AND 
     NEW.status NOT IN ('PLANNIFIEE', 'CONFIRMEE', 'ANNULEE') THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Transition invalide depuis PLANNIFIEE';
  END IF;

  -- Depuis CONFIRMEE
  IF OLD.status = 'CONFIRMEE' AND 
     NEW.status NOT IN ('CONFIRMEE', 'TERMINEE', 'ANNULEE') THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Transition invalide depuis CONFIRMEE';
  END IF;

  -- 3. Vérifier que la date est passée pour terminer
  IF NEW.status = 'TERMINEE' AND NEW.date > CURDATE() THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Impossible de terminer une séance future';
  END IF;

END;