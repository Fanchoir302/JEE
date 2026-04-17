package DAO;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import entity.Client;
import entity.Entreprise;
import entity.Photographe;
import entity.Personne;
import entity.Seance;
import entity.Statuts;

@ExtendWith(MockitoExtension.class)
public class SeanceDAOTest {

    @Mock
    Connection co;

    @Mock
    PreparedStatement pstmt;

    @Mock
    ResultSet rs;

    @Test
    public void creerSeanceDAO_insertsNewSeance() throws SQLException {
        PreparedStatement insert = mock(PreparedStatement.class);
        when(co.prepareStatement(startsWith("INSERT INTO Seance"))).thenReturn(insert);
        when(insert.executeUpdate()).thenReturn(1);

        Photographe photographe = new Photographe(1, "pabloPhoto", "pabloPhoto@test.fr", new ArrayList<>(), true);
        Client client = new Personne("0 rue du oui", "pabloPersonne@oui.fr", "picassiette", "pablo");
        client.setId(2);
        LocalDateTime date = LocalDateTime.now().plusDays(1);

        try (MockedStatic<SeanceDAO> seanceStatic = mockStatic(SeanceDAO.class, CALLS_REAL_METHODS)) {
            seanceStatic.when(() -> SeanceDAO.photographeDisponibleDAO(photographe, date, 60)).thenReturn(true);

            SeanceDAO.creerSeanceDAO(date, 60, "Studio", "Mariage", photographe, client, co);

            verify(insert).setTimestamp(1, Timestamp.valueOf(date));
            verify(insert).setInt(2, 60);
            verify(insert).setString(3, "Studio");
            verify(insert).setString(7, "Mariage");
            verify(insert).setInt(6, 1);
            verify(insert).setInt(8, 2);
            verify(insert).setString(4, "PLANIFIEE");
            verify(insert).executeUpdate();
        }
    }

    @Test
    public void supprimerSeanceDAO_executesDelete() throws SQLException {
        PreparedStatement delete = mock(PreparedStatement.class);
        when(co.prepareStatement("DELETE FROM Seance WHERE date = ? AND photographe = ?")).thenReturn(delete);
        when(delete.executeUpdate()).thenReturn(1);

        Photographe photographe = new Photographe(5, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        LocalDateTime date = LocalDateTime.now().plusDays(2);

        SeanceDAO.supprimerSeanceDAO(date, photographe, co);

        verify(delete).setTimestamp(1, Timestamp.valueOf(date));
        verify(delete).setInt(2, 5);
        verify(delete).executeUpdate();
    }

    @Test
    public void modifierSeanceDAO_updatesFieldsWithoutPhotographeChange() throws SQLException {
        PreparedStatement update = mock(PreparedStatement.class);
        when(co.prepareStatement(startsWith("UPDATE Seance SET"))).thenReturn(update);
        when(update.executeUpdate()).thenReturn(1);

        Photographe photographeActuel = new Photographe(6, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        LocalDateTime dateActuelle = LocalDateTime.now().plusDays(3);

        SeanceDAO.modifierSeanceDAO(dateActuelle, photographeActuel, null, null, "Nouveau Lieu", "Evenement", null, null, co);

        verify(update).setString(1, "Nouveau Lieu");
        verify(update).setString(2, "Evenement");
        verify(update).setTimestamp(3, Timestamp.valueOf(dateActuelle));
        verify(update).setInt(4, 6);
        verify(update).executeUpdate();
    }

    @Test
    public void changerStatutSeanceConfirmeeDAO_updatesStatusToConfirmee() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        PreparedStatement update = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(co.prepareStatement("SELECT status FROM Seance WHERE date = ? AND photographe = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getString("status")).thenReturn("PLANIFIEE");
        when(co.prepareStatement("UPDATE Seance SET status = 'CONFIRMEE' WHERE date = ? AND photographe = ?")).thenReturn(update);
        when(update.executeUpdate()).thenReturn(1);

        Photographe photographe = new Photographe(7, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        LocalDateTime date = LocalDateTime.now().plusDays(4);

        SeanceDAO.changerStatutSeanceConfirmeeDAO(date, photographe, co);

        verify(update).setTimestamp(1, Timestamp.valueOf(date));
        verify(update).setInt(2, 7);
        verify(update).executeUpdate();
    }

    @Test
    public void changerStatutSeanceTermineeDAO() throws SQLException {
        
    }



    @Test
    public void changerStatutSeanceTermineeDAO_updatesStatusToTerminee() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        PreparedStatement update = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(co.prepareStatement("SELECT status FROM Seance WHERE date = ? AND photographe = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getString("status")).thenReturn("CONFIRMEE");
        when(co.prepareStatement("UPDATE Seance SET status = 'TERMINEE' WHERE date = ? AND photographe = ?")).thenReturn(update);
        when(update.executeUpdate()).thenReturn(1);

        Photographe photographe = new Photographe(9, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        LocalDateTime date = LocalDateTime.now().minusDays(6);

        SeanceDAO.changerStatutSeanceTermineeDAO(date, photographe, co);

        verify(update).setTimestamp(1, Timestamp.valueOf(date));
        verify(update).setInt(2, 9);
        verify(update).executeUpdate();
    }

    @Test
    public void changerStatutSeanceTermineeDAO_throwsExceptionWhenNotConfirmee() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(co.prepareStatement("SELECT status FROM Seance WHERE date = ? AND photographe = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getString("status")).thenReturn("PLANIFIEE"); // Statut incorrect

        Photographe photographe = new Photographe(10, "mariephoto", "mariephoto@test.fr", new ArrayList<>(), true);
        LocalDateTime date = LocalDateTime.now().minusDays(7);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            SeanceDAO.changerStatutSeanceTermineeDAO(date, photographe, co);
        });

        assertEquals("La séance n'est pas CONFIRMEE", exception.getMessage());
    }


    @Test
    public void photographeDisponibleDAO_returnsFalseWhenOverlapExists() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);

        when(co.prepareStatement(startsWith("SELECT date, duree FROM Seance WHERE photographe = ?"))).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        LocalDateTime dateExistant = LocalDateTime.of(2026, 5, 1, 10, 0);
        when(result.next()).thenReturn(true, false);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(dateExistant);
        when(result.getInt("duree")).thenReturn(120);

        Photographe photographe = new Photographe(9, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        LocalDateTime dateTest = LocalDateTime.of(2026, 5, 1, 11, 0);

        assertFalse(SeanceDAO.photographeDisponibleDAO(photographe, dateTest, 60, dateExistant, photographe, co));
    }

    @Test
    public void obtenirSeanceParDateEtPhotographeIdDAO_returnsSeance() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement("SELECT * FROM Seance WHERE status = 'TERMINEE' AND date = ? AND photographe = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        LocalDateTime date = LocalDateTime.of(2026, 6, 1, 12, 0);
        when(result.getInt("duree")).thenReturn(90);
        when(result.getString("lieu")).thenReturn("Chez Pablo");
        when(result.getInt("photographe")).thenReturn(12);
        when(result.getInt("client")).thenReturn(22);
        when(result.getString("type")).thenReturn("Portrait");
        when(result.getBigDecimal("prix")).thenReturn(new BigDecimal("150"));

        Photographe photographe = new Photographe(12, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        Client client = new Personne("rue", "pabloPersonne@oui.fr", "picassiette", "pablo");

        //parceque dans obtenirseance blabla on fait appel au client et au photographe qui sont donc dans un autre classe
        //donc mockito static pour mocker les appels a methodes staiques
        try (MockedStatic<PhotographeDAO> photoMock = mockStatic(PhotographeDAO.class);
             MockedStatic<ClientDAO> clientMock = mockStatic(ClientDAO.class)) {
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(12)).thenReturn(photographe);
            clientMock.when(() -> ClientDAO.obtenirClientParIdDAO(22)).thenReturn(client);

            Seance seance = SeanceDAO.obtenirSeanceParDateEtPhotographeIdDAO(date, 12, co);

            assertNotNull(seance);
            assertEquals(date, seance.getDateSeance());
            assertEquals(90, seance.getdureeEnMinutes());
            assertEquals("Portrait", seance.getType());
            assertEquals(Statuts.TERMINEE, seance.getStatut());
        }
    }

    @Test
    public void listerSeanceDAO_returnsSeances() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement("SELECT * FROM Seance")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, false);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(LocalDateTime.of(2026, 7, 1, 15, 0));
        when(result.getInt("duree")).thenReturn(45);
        when(result.getString("lieu")).thenReturn("Studio");
        when(result.getInt("photographe")).thenReturn(13);
        when(result.getInt("client")).thenReturn(23);
        when(result.getString("type")).thenReturn("Famille");
        when(result.getBigDecimal("prix")).thenReturn(new BigDecimal("80"));
        when(result.getString("status")).thenReturn("PLANIFIEE");

        Photographe photographe = new Photographe(13, "picassiette", "pablo@test.fr", new ArrayList<>(), true);
        Client client = new Entreprise("adresse", "pabloentreprise@test.fr", "pablo entreprise");

        try (MockedStatic<PhotographeDAO> photoMock = mockStatic(PhotographeDAO.class);
             MockedStatic<ClientDAO> clientMock = mockStatic(ClientDAO.class)) {
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(13)).thenReturn(photographe);
            clientMock.when(() -> ClientDAO.obtenirClientParIdDAO(23)).thenReturn(client);

            ArrayList<Seance> seances = SeanceDAO.listerSeanceDAO(co);

            assertEquals(1, seances.size());
            assertEquals("Studio", seances.get(0).getLieu());
            assertEquals(Statuts.PLANIFIEE, seances.get(0).getStatut());
        }
    }

    @Test
    public void listerSeanceTermineeDAO_returnsSeances() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement("SELECT * FROM Seance WHERE status = 'TERMINEE'")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, false);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(LocalDateTime.of(2026, 8, 1, 10, 0));
        when(result.getInt("duree")).thenReturn(120);
        when(result.getString("lieu")).thenReturn("Galerie");
        when(result.getInt("photographe")).thenReturn(14);
        when(result.getInt("client")).thenReturn(24);
        when(result.getString("type")).thenReturn("Mariage");
        when(result.getBigDecimal("prix")).thenReturn(new BigDecimal("200"));
        when(result.getString("status")).thenReturn("TERMINEE");

        Photographe photographe = new Photographe(14, "picassiette", "pablo@test.fr", new ArrayList<>(), true);
        Client client = new Personne("adresse2", "pabloPersonne@oui.fr", "picassiette", "pablo");

        try (MockedStatic<PhotographeDAO> photoMock = mockStatic(PhotographeDAO.class);
             MockedStatic<ClientDAO> clientMock = mockStatic(ClientDAO.class)) {
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(14)).thenReturn(photographe);
            clientMock.when(() -> ClientDAO.obtenirClientParIdDAO(24)).thenReturn(client);

            ArrayList<Seance> seances = SeanceDAO.listerSeanceTermineeDAO(co);

            assertEquals(1, seances.size());
            assertEquals(Statuts.TERMINEE, seances.get(0).getStatut());
        }
    }

    @Test
    public void listerSeancesParClientDAO_returnsSeances() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement("SELECT * FROM Seance WHERE client = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, false);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(LocalDateTime.of(2026, 9, 1, 9, 0));
        when(result.getInt("duree")).thenReturn(90);
        when(result.getString("lieu")).thenReturn("Chapelle");
        when(result.getInt("photographe")).thenReturn(15);
        when(result.getString("type")).thenReturn("Portrait");
        when(result.getBigDecimal("prix")).thenReturn(new BigDecimal("140"));
        when(result.getString("status")).thenReturn("CONFIRMEE");

        Photographe photographe = new Photographe(15, "pablophoto", "pablophoto@test.fr", new ArrayList<>(), true);
        Client client = new Entreprise("0 rue du oui", "pabloentreprise@oui.fr", "pabloentreprise");
        client.setId(25);

        try (MockedStatic<PhotographeDAO> photoMock = mockStatic(PhotographeDAO.class)) {
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(15)).thenReturn(photographe);

            ArrayList<Seance> seances = SeanceDAO.listerSeancesParClientDAO(client, co);

            assertEquals(1, seances.size());
            assertEquals(15, seances.get(0).getPhotographeAssigne().getId());
            assertEquals(25, seances.get(0).getClientAssigne().getId());
        }
    }

    @Test
    public void listerSeancesParPhotographeDAO_returnsSeances() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement("SELECT * FROM Seance WHERE photographe = ?")).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, false);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(LocalDateTime.of(2026, 10, 1, 16, 0));
        when(result.getInt("duree")).thenReturn(30);
        when(result.getString("lieu")).thenReturn("Studio2");
        when(result.getInt("client")).thenReturn(26);
        when(result.getString("type")).thenReturn("Famille");
        when(result.getBigDecimal("prix")).thenReturn(new BigDecimal("40"));
        when(result.getString("status")).thenReturn("PLANIFIEE");

        Client client = new Personne("0 rue du oui3", "client3@test.fr", "pablo", "pablo");
        client.setId(26);
        Photographe photographe = new Photographe(16, "pika", "pablophoto", new ArrayList<>(), true);

        try (MockedStatic<ClientDAO> clientMock = mockStatic(ClientDAO.class)) {
            clientMock.when(() -> ClientDAO.obtenirClientParIdDAO(26)).thenReturn(client);

            ArrayList<Seance> seances = SeanceDAO.listerSeancesParPhotographeDAO(photographe, co);

            assertEquals(1, seances.size());
            assertEquals(16, seances.get(0).getPhotographeAssigne().getId());
            assertEquals(26, seances.get(0).getClientAssigne().getId());
        }
    }

    @Test
    public void listerSeanceDAOParPersonneEntreprise_returnsMixedClients() throws SQLException {
        PreparedStatement select = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(co.prepareStatement(startsWith("SELECT s.date, s.duree, s.lieu, s.type, s.status, s.photographe,"))).thenReturn(select);
        when(select.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, true, false);

        LocalDateTime date1 = LocalDateTime.of(2026, 11, 1, 10, 0);
        LocalDateTime date2 = LocalDateTime.of(2026, 11, 2, 11, 0);
        when(result.getObject("date", LocalDateTime.class)).thenReturn(date1, date2);
        when(result.getInt("duree")).thenReturn(60, 120);
        when(result.getString("lieu")).thenReturn("Eglise", "Salle");
        when(result.getString("type")).thenReturn("Mariage", "Famille");
        when(result.getString("status")).thenReturn("CONFIRMEE", "PLANIFIEE");
        when(result.getInt("photographe")).thenReturn(17, 18);
        when(result.getInt("client_id")).thenReturn(27, 28);
        when(result.getString("email")).thenReturn("personne@test.fr", "pabloentreprise@test.fr");
        when(result.getString("adresse")).thenReturn("0 rue du oui1", "0 rue du oui2");
        when(result.getString("p_nom")).thenReturn("picassiette", null);
        when(result.getString("p_prenom")).thenReturn("pablo", null);
        when(result.getString("e_raison")).thenReturn(null, "pablo entreprise");

        Photographe photographe1 = new Photographe(17, "pablophoto1", "pablophoto1@test.fr", new ArrayList<>(), true);
        Photographe photographe2 = new Photographe(18, "pablophoto2", "pablophoto2@test.fr", new ArrayList<>(), false);

        try (MockedStatic<PhotographeDAO> photoMock = mockStatic(PhotographeDAO.class)) {
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(17)).thenReturn(photographe1);
            photoMock.when(() -> PhotographeDAO.obtenirPhotographeParIdDAO(18)).thenReturn(photographe2);

            ArrayList<Seance> seances = SeanceDAO.listerSeanceDAOParPersonneEntreprise(co);

            assertEquals(2, seances.size());
            assertTrue(seances.get(0).getClientAssigne() instanceof Personne);
            assertTrue(seances.get(1).getClientAssigne() instanceof Entreprise);
            assertEquals(17, seances.get(0).getPhotographeAssigne().getId());
            assertEquals(18, seances.get(1).getPhotographeAssigne().getId());
        }
    }
}

