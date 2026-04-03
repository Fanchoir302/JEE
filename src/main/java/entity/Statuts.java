package entity;

/**
 * Énumération des statuts possibles pour une séance.
 * Les règles de transition sont :
 * - PLANIFIEE peut devenir CONFIRMEE ou ANNULEE
 * - CONFIRMEE peut devenir TERMINEE ou ANNULEE  
 * - TERMINEE et ANNULEE sont des états finaux
 */
public enum Statuts {
	/** Séance planifiée mais pas encore confirmée */
	PLANIFIEE, 
	/** Séance confirmée par le client */
	CONFIRMEE, 
	/** Séance terminée avec succès */
	TERMINEE, 
	/** Séance annulée */
	ANNULEE
};
