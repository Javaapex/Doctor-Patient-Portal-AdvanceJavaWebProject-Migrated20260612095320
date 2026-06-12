package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
    }

    @Test
    void testAddSpecialist_Succeeds() {
        // Arrange
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(true);

        // Act
        boolean result = specialistDAO.addSpecialist(specialistName);

        // Assert
        verify(pstmt, times(1)).setString(1, specialistName);
        verify(pstmt, times(1)).executeUpdate();
        verify(conn, times(1)).prepareStatement(anyString());
        assertTrue(result);
    }

    @Test
    void testAddSpecialist_Fails() {
        // Arrange
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(false);

        // Act and Assert
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
    }

    @Test
    void testAddSpecialist_NullInput() {
        // Act and Assert
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(null));
    }

    @Test
    void testGetAllSpecialist_EmptyList() {
        // Arrange
        when(resultSet.next()).thenReturn(false);

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        assertTrue(specialists.isEmpty());
    }

    @Test
    void testGetAllSpecialist_SingleSpecialist() {
        // Arrange
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString(2)).thenReturn(specialistName);

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        assertEquals(1, specialists.size());
        Specialist specialist = specialists.get(0);
        assertEquals(1, specialist.getId());
        assertEquals(specialistName, specialist.getSpecialistName());
    }

    @Test
    void testGetAllSpecialist_MultipleSpecialists() {
        // Arrange
        String specialistName1 = "Test Specialist 1";
        String specialistName2 = "Test Specialist 2";
        when(resultSet.next()).thenReturn(true).thenReturn(true);
        when(resultSet.getString(2)).thenReturn(specialistName1).thenReturn(specialistName2);

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        assertEquals(2, specialists.size());
        Specialist specialist1 = specialists.get(0);
        assertEquals(1, specialist1.getId());
        assertEquals(specialistName1, specialist1.getSpecialistName());
        Specialist specialist2 = specialists.get(1);
        assertEquals(2, specialist2.getId());
        assertEquals(specialistName2, specialist2.getSpecialistName());
    }
}