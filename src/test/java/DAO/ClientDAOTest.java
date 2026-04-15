package DAO;


import entity.Client;
import entity.Personne;
import entity.Entreprise;

import java.util.ArrayList;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.when;

import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import org.mockito.junit.jupiter.MockitoExtension;
import java.sql.*;

@ExtendWith(MockitoExtension.class)
public class ClientDAOTest {

    @Mock
    Connection co;

    @Mock
    PreparedStatement st;

    @Mock
    PreparedStatement st2;

    @Mock
    PreparedStatement st3;

    @Mock
    PreparedStatement st4;

    @Mock
    ResultSet rs;

    @Mock
    ResultSet rs2;



  
    @Test
    public void obtenirClientParIdTest1() throws SQLException {
        // Injection de la connexion sans MockedStatic!
        
        // le select pour savoir si c'est une personne
        when(co.prepareStatement(startsWith("SELECT c.email, c.adresse, p.nom, p.prenom "+
                "FROM Client c " +
                "INNER JOIN Personne"))).thenReturn(st);

        when(st.executeQuery()).thenReturn(rs);

        // je veux que la requete renvoie une seule ligne de la table personne
        when(rs.next()).thenReturn(true, false);

        when(rs.getString("adresse")).thenReturn("adresse de pablo");
        when(rs.getString("email")).thenReturn("pablo@oui.fr");
        when(rs.getString("nom")).thenReturn("picassiette");
        when(rs.getString("prenom")).thenReturn("pablo");

        // on appelle la moethode en donnant la fausse connexion
        Client c = ClientDAO.obtenirClientParIdDAO(1, co);

        assertNotNull(c);
        assert(c instanceof Personne);
        assertEquals(1,c.getId());

        assertEquals("adresse de pablo", c.getAdressePostale());
        assertEquals("pablo@oui.fr", c.getEmail());
        assertEquals("picassiette", ((Personne)c).getNom());
        assertEquals("pablo", ((Personne)c).getPrenom());
    }




    @Test 
    public void obtenirClientParIdTest2() throws SQLException {


        //pour gerer le debut de la fonction qui cherche d'abord si c'est une personne mais je eveux une entreprise
        when(co.prepareStatement(startsWith("SELECT c.email, c.adresse, p.nom, p.prenom "+
                "FROM Client c " +
                "INNER JOIN Personne"))).thenReturn(st);
        when(st.executeQuery()).thenReturn(rs);
        // je veux que la requete renvoie 0 ligne pour dire que en fait c'est pas une personne quon cherche
        when(rs.next()).thenReturn(false);


        // le select pour savoir si c'est une entreprise
        when(co.prepareStatement(startsWith("SELECT c.email, c.adresse, e.raisonSociale " +
                "FROM Client c " +
                "INNER JOIN Entreprise"))).thenReturn(st2);
        when(st2.executeQuery()).thenReturn(rs2);
        when(rs2.next()).thenReturn(true, false);

        when(rs2.getString("adresse")).thenReturn("adresse de pablo entreprise");
        when(rs2.getString("email")).thenReturn("entreprise@oui.fr");
        when(rs2.getString("raisonSociale")).thenReturn("pabloEntreprise");

        //on appelle la methode avec une fausse connexion
        Client c = ClientDAO.obtenirClientParIdDAO(1, co);

        assertNotNull(c);
        assert(c instanceof Entreprise);
        assertEquals(1,c.getId());

        assertEquals("adresse de pablo entreprise", c.getAdressePostale());
        assertEquals("entreprise@oui.fr", c.getEmail());
        assertEquals("pabloEntreprise", ((Entreprise)c).getRaisonSociale());
    }



    @Test 
    public void obtenirClientParIdTest3() throws SQLException {


        //pour gerer le debut de la fonction qui cherche d'abord si c'est une personne 
        when(co.prepareStatement(startsWith("SELECT c.email, c.adresse, p.nom, p.prenom "+
                "FROM Client c " +
                "INNER JOIN Personne"))).thenReturn(st);
        when(st.executeQuery()).thenReturn(rs);
        // je veux que la requete renvoie 0 ligne
        when(rs.next()).thenReturn(false);

        // le select pour savoir si c'est une entreprise
        when(co.prepareStatement(startsWith("SELECT c.email, c.adresse, e.raisonSociale " +
                "FROM Client c " +
                "INNER JOIN Entreprise"))).thenReturn(st2);
        when(st2.executeQuery()).thenReturn(rs2);
        when(rs2.next()).thenReturn(false);

        //cest ni une personne ni une entreprise alors la methode doit renvoyer null

        //on appelle la methode avec une fausse connexion
        Client c = ClientDAO.obtenirClientParIdDAO(1, co);

        assertEquals(null, c);
       
    }



    @Test
    public void obtenirClientParEmailTest() throws SQLException {
       //pour gerer le debut de la fonction qui cherche d'abord si c'est une personne mais je eveux une entreprise
        when(co.prepareStatement(startsWith("SELECT c.id, c.email, c.adresse, p.nom, p.prenom " +
						"FROM Client c " +
						"INNER JOIN Personne"))).thenReturn(st);
        when(st.executeQuery()).thenReturn(rs);
        // je veux que la requete renvoie 0 ligne pour dire que en fait c'est pas une personne quon cherche
        when(rs.next()).thenReturn(false);


        // le select pour savoir si c'est une entreprise
        when(co.prepareStatement(startsWith("SELECT c.id, c.email, c.adresse, e.raisonSociale " +
						 "FROM Client c " +
						"INNER JOIN Entreprise"))).thenReturn(st2);
        when(st2.executeQuery()).thenReturn(rs2);
        when(rs2.next()).thenReturn(true, false);

        when(rs2.getString("adresse")).thenReturn("adresse de pablo entreprise");
        when(rs2.getString("email")).thenReturn("entreprise@oui.fr");
        when(rs2.getString("raisonSociale")).thenReturn("pabloEntreprise");
        when(rs2.getInt("id")).thenReturn(17);

        //on appelle la methode avec une fausse connexion
        Client c = ClientDAO.obtenirClientParEmailDAO("entreprise@oui.fr", co);

        assertNotNull(c);
        assert(c instanceof Entreprise);
        assertEquals("entreprise@oui.fr",c.getEmail());
        assertEquals(17, c.getId());
        assertEquals("adresse de pablo entreprise", c.getAdressePostale());
        assertEquals("pabloEntreprise", ((Entreprise)c).getRaisonSociale());
    }




	@Test
    public void listerClientTest() throws SQLException {
		//je veux une liste avec une personne et une entreprise dedans

        // Mocker les statements pour personnes et entreprises
        when(co.prepareStatement(startsWith("SELECT c.id, c.email, c.adresse, p.nom, p.prenom " +
                "FROM Client c " +
                "INNER JOIN Personne"))).thenReturn(st);
        when(st.executeQuery()).thenReturn(rs);

        // Simuler une personne
        when(rs.next()).thenReturn(true, false);
        when(rs.getInt("id")).thenReturn(1);
        when(rs.getString("adresse")).thenReturn("adresse personne");
        when(rs.getString("email")).thenReturn("personne@test.fr");
        when(rs.getString("nom")).thenReturn("Picassiette");
        when(rs.getString("prenom")).thenReturn("Pablo");

        // Mocker pour entreprises
        when(co.prepareStatement(startsWith("SELECT c.id, c.email, c.adresse, e.raisonSociale " +
                "FROM Client c " +
                "INNER JOIN Entreprise"))).thenReturn(st2);
        when(st2.executeQuery()).thenReturn(rs2);

        // Simuler une entreprise
        when(rs2.next()).thenReturn(true, false);
        when(rs2.getInt("id")).thenReturn(2);
        when(rs2.getString("adresse")).thenReturn("adresse entreprise");
        when(rs2.getString("email")).thenReturn("entreprise@test.fr");
        when(rs2.getString("raisonSociale")).thenReturn("Pablo Entreprise");

        // Appeler la méthode
        ArrayList<Client> clients = ClientDAO.listerClientDAO(co);

        // Vérifications
        assertNotNull(clients);
        assertEquals(2, clients.size());
        assert(clients.get(0) instanceof Personne);
        assertEquals(1, clients.get(0).getId());
        assertEquals("adresse personne", clients.get(0).getAdressePostale());
        assertEquals("personne@test.fr", clients.get(0).getEmail());
        assertEquals("Picassiette", ((Personne)clients.get(0)).getNom());
        assertEquals("Pablo", ((Personne)clients.get(0)).getPrenom());

        assert(clients.get(1) instanceof Entreprise);
        assertEquals(2, clients.get(1).getId());
        assertEquals("adresse entreprise", clients.get(1).getAdressePostale());
        assertEquals("entreprise@test.fr", clients.get(1).getEmail());
		assertEquals("Pablo Entreprise", ((Entreprise)clients.get(1)).getRaisonSociale());


	}


    @Test
    public void creerPersonneTest() throws SQLException {
        // Mocker pour insert Client
        when(co.prepareStatement("INSERT INTO Client (adresse, email) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)).thenReturn(st);
        when(st.executeUpdate()).thenReturn(1);
        when(st.getGeneratedKeys()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt(1)).thenReturn(10);

        // Mocker pour insert Personne
        when(co.prepareStatement("INSERT INTO Personne (id, nom, prenom) VALUES (?, ?, ?)")).thenReturn(st2);
        when(st2.executeUpdate()).thenReturn(1);

        // Appeler la méthode
        ClientDAO.creerPersonneDAO("123 Rue Test", "test@test.fr", "Test", "User", co);

        // Vérifications
        verify(st).setString(1, "123 Rue Test");
        verify(st).setString(2, "test@test.fr");
        verify(st).executeUpdate();
        verify(st2).setInt(1, 10);
        verify(st2).setString(2, "Test");
        verify(st2).setString(3, "User");
        verify(st2).executeUpdate();
    }

    @Test
    public void creerEntrepriseTest() throws SQLException {
        // Mocker pour insert Client
        when(co.prepareStatement("INSERT INTO Client (adresse, email) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)).thenReturn(st);
        when(st.executeUpdate()).thenReturn(1);
        when(st.getGeneratedKeys()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt(1)).thenReturn(11);

        // Mocker pour insert Entreprise
        when(co.prepareStatement("INSERT INTO Entreprise (id, raisonSociale) VALUES (?, ?)")).thenReturn(st2);
        when(st2.executeUpdate()).thenReturn(1);

        // Appeler la méthode
        ClientDAO.creerEntrepriseDAO("456 Rue Entreprise", "entreprise@test.fr", "Test Corp", co);

        // Vérifications
        verify(st).setString(1, "456 Rue Entreprise");
        verify(st).setString(2, "entreprise@test.fr");
        verify(st).executeUpdate();
        verify(st2).setInt(1, 11);
        verify(st2).setString(2, "Test Corp");
        verify(st2).executeUpdate();
    }

    @Test
    public void modifierPersonneTest() throws SQLException {
        // Mocker pour update Client (adresse et email)
        when(co.prepareStatement(startsWith("UPDATE Client SET"))).thenReturn(st);
        when(st.executeUpdate()).thenReturn(1);

        // Mocker pour update Personne (nom et prenom)
        when(co.prepareStatement(startsWith("UPDATE Personne SET"))).thenReturn(st2);
        when(st2.executeUpdate()).thenReturn(1);

        // Appeler la méthode
        ClientDAO.modifierPersonneDAO(1, "Nouvelle Adresse", "nouveau@email.fr", "NouveauNom", "NouveauPrenom", co);

        // Vérifications pour Client
        verify(st).setObject(1, "Nouvelle Adresse");
        verify(st).setObject(2, "nouveau@email.fr");
        verify(st).setInt(3, 1);
        verify(st).executeUpdate();

        // Vérifications pour Personne
        verify(st2).setObject(1, "NouveauNom");
        verify(st2).setObject(2, "NouveauPrenom");
        verify(st2).setInt(3, 1);
        verify(st2).executeUpdate();
    }

    @Test
    public void modifierEntrepriseTest() throws SQLException {
        // Mocker pour update Client (adresse et email)
        when(co.prepareStatement(startsWith("UPDATE Client SET"))).thenReturn(st);
        when(st.executeUpdate()).thenReturn(1);

        // Mocker pour update Entreprise (raisonSociale)
        when(co.prepareStatement("UPDATE Entreprise SET raisonSociale = ? WHERE id = ?")).thenReturn(st2);
        when(st2.executeUpdate()).thenReturn(1);

        // Appeler la méthode
        ClientDAO.modifierEntrepriseDAO(2, "Nouvelle Adresse Entreprise", "nouveau@entreprise.fr", "Nouvelle Raison Sociale", co);

        // Vérifications pour Client
        verify(st).setObject(1, "Nouvelle Adresse Entreprise");
        verify(st).setObject(2, "nouveau@entreprise.fr");
        verify(st).setInt(3, 2);
        verify(st).executeUpdate();

        // Vérifications pour Entreprise
        verify(st2).setString(1, "Nouvelle Raison Sociale");
        verify(st2).setInt(2, 2);
        verify(st2).executeUpdate();
    }

    @Test
    public void supprimerClientTest() throws SQLException {
        // Mocker pour delete Seance
        when(co.prepareStatement("DELETE FROM Seance WHERE client = ?")).thenReturn(st);
        when(st.executeUpdate()).thenReturn(1);

        // Mocker pour delete Personne
        when(co.prepareStatement("DELETE FROM Personne WHERE id = ?")).thenReturn(st2);
        when(st2.executeUpdate()).thenReturn(1);

        // Mocker pour delete Entreprise
        when(co.prepareStatement("DELETE FROM Entreprise WHERE id = ?")).thenReturn(st3);
        when(st3.executeUpdate()).thenReturn(1);

        // Mocker pour delete Client
        when(co.prepareStatement("DELETE FROM Client WHERE id = ?")).thenReturn(st4);
        when(st4.executeUpdate()).thenReturn(1);

        // Appeler la méthode
        ClientDAO.supprimerClientDAO(3, co);

        // Vérifications
        verify(st).setInt(1, 3);
        verify(st).executeUpdate();

        verify(st2).setInt(1, 3);
        verify(st2).executeUpdate();

        verify(st3).setInt(1, 3);
        verify(st3).executeUpdate();

        verify(st4).setInt(1, 3);
        verify(st4).executeUpdate();
    }
}

