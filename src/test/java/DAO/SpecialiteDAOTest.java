package DAO;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class SpecialiteDAOTest {

    @Mock
    Connection co;

    @Mock
    PreparedStatement pstmt;

    @Mock
    ResultSet rs;

    @Test
    public void estSpecialiste_returnsTrueWhenFound() throws SQLException {
        when(co.prepareStatement("SELECT * FROM EstSpecialiste WHERE photographe = ? AND specialite LIKE ?")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true);

        assertTrue(SpecialiteDAO.estSpecialiste(1, "Mariage", co));
        verify(pstmt).setInt(1, 1);
        verify(pstmt).setString(2, "%Mariage%");
    }

    @Test
    public void ajouterSpecialite_executesInsert() throws SQLException {
        when(co.prepareStatement("INSERT INTO EstSpecialiste (photographe, specialite) VALUES (?, ?)")).thenReturn(pstmt);
        when(pstmt.executeUpdate()).thenReturn(1);

        SpecialiteDAO.ajouterSpecialite(2, "Portrait", co);

        verify(pstmt).setInt(1, 2);
        verify(pstmt).setString(2, "Portrait");
        verify(pstmt).executeUpdate();
    }

    @Test
    public void supprimerSpecialite_executesDelete() throws SQLException {
        when(co.prepareStatement("DELETE FROM EstSpecialiste WHERE photographe = ? AND specialite LIKE ?")).thenReturn(pstmt);
        when(pstmt.executeUpdate()).thenReturn(1);

        SpecialiteDAO.supprimerSpecialite(3, "Famille", co);

        verify(pstmt).setInt(1, 3);
        verify(pstmt).setString(2, "%Famille%");
        verify(pstmt).executeUpdate();
    }

    @Test
    public void listerSpecialites_returnsList() throws SQLException {
        when(co.prepareStatement("SELECT specialite FROM EstSpecialiste WHERE photographe = ?")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true, true, false);
        when(rs.getString("specialite")).thenReturn("Mariage", "Portrait");

        ArrayList<String> specialites = SpecialiteDAO.listerSpecialites(4, co);

        assertEquals(2, specialites.size());
        assertEquals("Mariage", specialites.get(0));
        assertEquals("Portrait", specialites.get(1));
    }

    @Test
    public void listerToutesSpecialites_returnsList() throws SQLException {
        when(co.prepareStatement("SELECT nom FROM Specialite")).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true, false);
        when(rs.getString("nom")).thenReturn("Mariage");

        ArrayList<String> specialites = SpecialiteDAO.listerToutesSpecialites(co);

        assertEquals(1, specialites.size());
        assertEquals("Mariage", specialites.get(0));
    }
}

