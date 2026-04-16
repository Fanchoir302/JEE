package DAO;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import entity.Photographe;

@ExtendWith(MockitoExtension.class)
public class PhotographeDAOTest {

    @Mock
    Connection co;

    @Mock
    PreparedStatement pstmt;

    @Mock
    ResultSet rs;

    @Test
    public void obtenirPhotographeParIdDAO_returnsPhotographeAvecSpecialites() throws SQLException {
        when(co.prepareStatement("SELECT * FROM Photographe WHERE id = ?")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getString("nom")).thenReturn("pablophoto");
        when(rs.getString("email")).thenReturn("pablophoto@test.fr");
        when(rs.getBoolean("estActif")).thenReturn(true);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(1)).thenReturn(new ArrayList<>(List.of("Mariage", "Portrait")));

            Photographe photographe = PhotographeDAO.obtenirPhotographeParIdDAO(1, co);

            assertNotNull(photographe);
            assertEquals(1, photographe.getId());
            assertEquals("pablophoto", photographe.getNom());
            assertEquals("pablophoto@test.fr", photographe.getEmail());
            assertEquals(2, photographe.getSpecialites().size());
            assertTrue(photographe.isEstActif());
        }
    }

    @Test
    public void obtenirPhotographeParNomDAO_returnsPhotographe() throws SQLException {
        when(co.prepareStatement("SELECT * FROM Photographe WHERE nom = ?")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getInt("id")).thenReturn(5);
        when(rs.getString("nom")).thenReturn("pablophoto");
        when(rs.getString("email")).thenReturn("pablophoto@test.fr");
        when(rs.getBoolean("estActif")).thenReturn(false);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(5)).thenReturn(new ArrayList<>(List.of("Entreprise")));

            Photographe photographe = PhotographeDAO.obtenirPhotographeParNomDAO("pablophoto", co);

            assertNotNull(photographe);
            assertEquals(5, photographe.getId());
            assertEquals("pablophoto", photographe.getNom());
            assertFalse(photographe.isEstActif());
            assertEquals(1, photographe.getSpecialites().size());
        }
    }

    @Test
    public void listerPhotographeDAO_returnsListe() throws SQLException {
        
        
        when(co.prepareStatement("SELECT * FROM Photographe")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);
        when(rs.getInt("id")).thenReturn(7);
        when(rs.getString("nom")).thenReturn("pablophoto");
        when(rs.getString("email")).thenReturn("pablophoto@test.fr");
        when(rs.getBoolean("estActif")).thenReturn(true);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(7)).thenReturn(new ArrayList<>(List.of("Mode")));

            List<Photographe> photographes = PhotographeDAO.listerPhotographeDAO(co);

            assertNotNull(photographes);
            assertEquals(1, photographes.size());
            assertEquals("pablophoto", photographes.get(0).getNom());
        }
    }




    @Test
    public void listerIdPhotographeDAO_returnsIds() throws SQLException {
        when(co.prepareStatement("SELECT id FROM Photographe")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true, true, false);
        when(rs.getInt("id")).thenReturn(10, 11);

        ArrayList<Integer> ids = PhotographeDAO.listerIdPhotographeDAO(co);

        assertEquals(2, ids.size());
        assertEquals(10, ids.get(0));
        assertEquals(11, ids.get(1));
    }

    @Test
    public void creerPhotographeDAO_insererPhotographeEtSpecialites() throws SQLException {
        PreparedStatement pstmtInsert = mock(PreparedStatement.class);
        PreparedStatement pstmtQuery = mock(PreparedStatement.class);
        ResultSet rsQuery = mock(ResultSet.class);

        when(co.prepareStatement("INSERT INTO Photographe (nom, email, estActif) VALUES (?, ?, ?)")).thenReturn(pstmtInsert);
        when(co.prepareStatement("SELECT id FROM Photographe WHERE nom = ? AND email = ?")).thenReturn(pstmtQuery);
        when(pstmtInsert.executeUpdate()).thenReturn(1);
        when(pstmtQuery.executeQuery()).thenReturn(rsQuery);
        when(rsQuery.next()).thenReturn(true);
        when(rsQuery.getInt("id")).thenReturn(13);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            ArrayList<String> specialites = new ArrayList<>();
            specialites.add("Mariage");
            specialites.add("Famille");

            PhotographeDAO.creerPhotographeDAO("pablophoto", "pablophoto@test.fr", specialites, true, co);

            verify(pstmtInsert).setString(1, "pablophoto");
            verify(pstmtInsert).setString(2, "pablophoto@test.fr");
            verify(pstmtInsert).setBoolean(3, true);
            verify(pstmtInsert).executeUpdate();

            verify(pstmtQuery).setString(1, "pablophoto");
            verify(pstmtQuery).setString(2, "pablophoto@test.fr");
            verify(pstmtQuery).executeQuery();
            specialiteMock.verify(() -> SpecialiteDAO.ajouterSpecialite(13, "Mariage"));
            specialiteMock.verify(() -> SpecialiteDAO.ajouterSpecialite(13, "Famille"));
        }
    }



    @Test
    public void modifierPhotographeDAO_metAJourPhotographeEtSpecialites() throws SQLException {
        PreparedStatement pstmtUpdate = mock(PreparedStatement.class);
        when(co.prepareStatement(startsWith("UPDATE Photographe SET"))).thenReturn(pstmtUpdate);
        when(pstmtUpdate.executeUpdate()).thenReturn(1);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            ArrayList<String> anciennes = new ArrayList<>();
            anciennes.add("Reportage");
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(20)).thenReturn(anciennes);

            PhotographeDAO.modifierPhotographeDAO(20, "pablophoto", "pablophoto@test.fr", new ArrayList<>(List.of("Publicite")), co);

            verify(pstmtUpdate).setString(1, "pablophoto");
            verify(pstmtUpdate).setString(2, "pablophoto@test.fr");
            verify(pstmtUpdate).setInt(3, 20);
            specialiteMock.verify(() -> SpecialiteDAO.supprimerSpecialite(20, "Reportage"));
            specialiteMock.verify(() -> SpecialiteDAO.ajouterSpecialite(20, "Publicite"));
        }
    }

    @Test
    public void supprimerPhotographeDAO_supprimePhotographeEtSesSeances() throws SQLException {
        PreparedStatement pstmtDeletePhotographe = mock(PreparedStatement.class);
        PreparedStatement pstmtDeleteSeances = mock(PreparedStatement.class);
        when(co.prepareStatement("DELETE FROM Photographe WHERE id = ?")).thenReturn(pstmtDeletePhotographe);
        when(co.prepareStatement("DELETE FROM Seance WHERE Photographe = ?")).thenReturn(pstmtDeleteSeances);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(30)).thenReturn(new ArrayList<>(List.of("Famille", "Mode")));

            PhotographeDAO.supprimerPhotographeDAO(30, co);

            specialiteMock.verify(() -> SpecialiteDAO.supprimerSpecialite(30, "Famille"));
            specialiteMock.verify(() -> SpecialiteDAO.supprimerSpecialite(30, "Mode"));
            verify(pstmtDeletePhotographe).setInt(1, 30);
            verify(pstmtDeletePhotographe).executeUpdate();
            verify(pstmtDeleteSeances).setInt(1, 30);
            verify(pstmtDeleteSeances).executeUpdate();
        }
    }

    @Test
    public void changerStatutPhotographeDAO_desactivePhotographeEtSupprimeSeances() throws SQLException {
        PreparedStatement pstmtSelect = mock(PreparedStatement.class);
        PreparedStatement pstmtDeleteSeances = mock(PreparedStatement.class);
        PreparedStatement pstmtUpdate = mock(PreparedStatement.class);
        ResultSet rsSelect = mock(ResultSet.class);

        when(co.prepareStatement("SELECT estActif FROM Photographe WHERE id = ?")).thenReturn(pstmtSelect);
        when(pstmtSelect.executeQuery()).thenReturn(rsSelect);
        when(rsSelect.next()).thenReturn(true);
        when(rsSelect.getBoolean("estActif")).thenReturn(true);
        when(co.prepareStatement("DELETE FROM Seance WHERE Photographe = ? AND (status = ? OR status = ?)")).thenReturn(pstmtDeleteSeances);
        when(co.prepareStatement("UPDATE Photographe SET estActif = ? WHERE id = ?")).thenReturn(pstmtUpdate);
        when(pstmtDeleteSeances.executeUpdate()).thenReturn(1);
        when(pstmtUpdate.executeUpdate()).thenReturn(1);

        PhotographeDAO.changerStatutPhotographeDAO(40, co);

        verify(pstmtSelect).setInt(1, 40);
        verify(pstmtDeleteSeances).setInt(1, 40);
        verify(pstmtDeleteSeances).setString(2, "PLANIFIEE");
        verify(pstmtDeleteSeances).setString(3, "CONFIRMEE");
        verify(pstmtUpdate).setBoolean(1, false);
        verify(pstmtUpdate).setInt(2, 40);
    }

    @Test
    public void listerPhotographeParSpecialiteDAO_returnsPhotographes() throws SQLException {
        PreparedStatement pstmtSpecialite = mock(PreparedStatement.class);
        ResultSet rsSpecialite = mock(ResultSet.class);
        when(co.prepareStatement(startsWith("SELECT p.id, p.nom, p.email, p.estActif"))).thenReturn(pstmtSpecialite);
        when(pstmtSpecialite.executeQuery()).thenReturn(rsSpecialite);
        when(rsSpecialite.next()).thenReturn(true, false);
        when(rsSpecialite.getInt("id")).thenReturn(55);
        when(rsSpecialite.getString("nom")).thenReturn("pablophoto");
        when(rsSpecialite.getString("email")).thenReturn("pablophoto@test.fr");
        when(rsSpecialite.getBoolean("estActif")).thenReturn(true);

        try (MockedStatic<SpecialiteDAO> specialiteMock = mockStatic(SpecialiteDAO.class)) {
            specialiteMock.when(() -> SpecialiteDAO.listerSpecialites(55)).thenReturn(new ArrayList<>(List.of("Mariage")));

            var photographes = PhotographeDAO.listerPhotographeParSpecialite("Mariage", co);

            assertEquals(1, photographes.size());
            assertEquals("pablophoto", photographes.get(0).getNom());
            assertEquals("pablophoto@test.fr", photographes.get(0).getEmail());
        }
    }

    @Test
    public void top5PhotographeParNombreSeancesDAO_returnsResultList() throws SQLException {
        PreparedStatement pstmtTop = mock(PreparedStatement.class);
        ResultSet rsTop = mock(ResultSet.class);
        when(co.prepareStatement(startsWith("SELECT p.id, p.nom,"))).thenReturn(pstmtTop);
        when(pstmtTop.executeQuery()).thenReturn(rsTop);

        //je teste jutste comme s'il y avait que  seul photographe dans le top au lieu de 5 parce que flemme
        when(rsTop.next()).thenReturn(true, false);
        when(rsTop.getInt("id")).thenReturn(2);
        when(rsTop.getString("nom")).thenReturn("pablo");
        when(rsTop.getInt("nbSeances")).thenReturn(7);

        var couples = PhotographeDAO.top5PhotographeParNombreSeances(co);

        assertEquals(1, couples.size());
        assertArrayEquals(new Object[]{2, "pablo", 7}, couples.get(0));
    }

    @Test
    public void top5PhotographesParDureeCumuleeSeancesDAO_returnsResultList() throws SQLException {
        PreparedStatement pstmtTop = mock(PreparedStatement.class);
        ResultSet rsTop = mock(ResultSet.class);
        when(co.prepareStatement(startsWith("SELECT p.id, p.nom,"))).thenReturn(pstmtTop);
        when(pstmtTop.executeQuery()).thenReturn(rsTop);

        //pareil ici j'ai que un truc dans le top au lieu de 5 pour faire simple
        when(rsTop.next()).thenReturn(true, false);
        when(rsTop.getInt("id")).thenReturn(3);
        when(rsTop.getString("nom")).thenReturn("pablo");
        when(rsTop.getInt("dureeCumulee")).thenReturn(180);

        var couples = PhotographeDAO.top5PhotographesParDureeCumuleeSeances(co);

        assertEquals(1, couples.size());
        assertArrayEquals(new Object[]{3, "pablo", 180}, couples.get(0));
    }
}

