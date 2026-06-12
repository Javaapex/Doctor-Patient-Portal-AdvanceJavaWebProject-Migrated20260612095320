package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.dao.UserDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorLoginServlet doctorLoginServlet;

    @BeforeEach
    void setup() {
        when(request.getParameter("email")).thenReturn("testEmail");
        when(request.getParameter("password")).thenReturn("testPassword");
        when(request.getSession()).thenReturn(session);
        when(DBConnection.getConn()).thenReturn(dbConnection);
    }

    @Test
    void testDoPostValidLogin() throws ServletException, IOException {
        // Arrange
        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(new Doctor());

        // Act
        doctorLoginServlet.doPost(request, response);

        // Assert
        verify(session).setAttribute("doctorObj", any(Doctor.class));
        verify(response).sendRedirect("doctor/index.jsp");
    }

    @Test
    void testDoPostInvalidLogin() throws ServletException, IOException {
        // Arrange
        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(null);

        // Act
        doctorLoginServlet.doPost(request, response);

        // Assert
        verify(session).setAttribute("errorMsg", "Invalid email or password");
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoPostNullEmail() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }

    @Test
    void testDoPostNullPassword() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("password")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }

    @Test
    void testDoPostEmptyEmail() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }

    @Test
    void testDoPostEmptyPassword() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("password")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }
}