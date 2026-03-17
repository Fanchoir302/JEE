package main.controller;

import main.DAO.SeanceDAO;
import main.entity.Seance;

public class SeanceController {
	
	
	public void supprimer(Seance s) {
		supprimerSeanceDAO(s.getId());
	}
}
