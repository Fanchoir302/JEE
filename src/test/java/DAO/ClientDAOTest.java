package DAO;


import entity.Client;
import entity.Personne;
import entity.Entreprise;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.when;

import org.mockito.Mock;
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
        // le select pour savoir si c'est une personne
        when(co.prepareStatement(startsWith("SELECT c.id, c.email, c.adresse, p.nom, p.prenom " +
                "FROM Client c " +
                "INNER JOIN Personne" ))).thenReturn(st);

        when(st.executeQuery()).thenReturn(rs);

        // je veux que la requete renvoie une seule ligne de la table personne
        when(rs.next()).thenReturn(true, false);
    }
}

