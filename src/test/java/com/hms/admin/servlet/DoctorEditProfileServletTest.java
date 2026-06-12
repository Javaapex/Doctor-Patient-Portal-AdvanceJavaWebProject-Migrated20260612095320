package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO docDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(req.getParameter("fullName")).thenReturn("John Doe");
        when(req.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(req.getParameter("qualification")).thenReturn("MD");
        when(req.getParameter("specialist")).thenReturn("Cardiology");
        when(req.getParameter("email")).thenReturn("john.doe@example.com");
        when(req.getParameter("phone")).thenReturn("1234567890");
        when(req.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPostValidInput() throws ServletException, IOException {
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(docDAO.getDoctorById(anyInt())).thenReturn(new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", ""));

        servlet.doPost(req, resp);

        verify(session).setAttribute("successMsgForD", "Doctor update Successfully");
        verify(session).setAttribute("doctorObj", new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", ""));
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    public void testDoPostInvalidInput() throws ServletException, IOException {
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        servlet.doPost(req, resp);

        verify(session).setAttribute("errorMsgForD", "Something went wrong on server!");
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    public void testDoPostNullInput() throws ServletException, IOException {
        when(req.getParameter("fullName")).thenReturn(null);
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);

        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    public void testDoPostEmptyInput() throws ServletException, IOException {
        when(req.getParameter("fullName")).thenReturn("");
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);

        assertThrows(NumberFormatException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    public void testDoPostException() throws ServletException, IOException {
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenThrow(new Exception("Test exception"));

        assertThrows(Exception.class, () -> servlet.doPost(req, resp));
    }
}