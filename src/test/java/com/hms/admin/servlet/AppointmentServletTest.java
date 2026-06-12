package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AppointmentServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private AppointmentServlet appointmentServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2022-01-01");
        when(request.getParameter("email")).thenReturn("john@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Disease 1");
        when(request.getParameter("doctorNameSelect")).thenReturn("1");
        when(request.getParameter("address")).thenReturn("Address 1");
    }

    @Test
    public void testDoPost_WithValidInput() throws ServletException, IOException {
        when(dbConnection.getConn()).thenReturn(null);
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);

        appointmentServlet.doPost(request, response);

        verify(request).getSession();
        verify(response).setAttribute("successMsg", "Appointment is recorded Successfully.");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithInvalidInput() throws ServletException, IOException {
        when(dbConnection.getConn()).thenReturn(null);
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);

        appointmentServlet.doPost(request, response);

        verify(request).getSession();
        verify(response).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithNullUserId() throws ServletException, IOException {
        when(request.getParameter("userId")).thenReturn(null);

        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_WithNullFullName() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn(null);

        appointmentServlet.doPost(request, response);

        verify(request).getSession();
        verify(response).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    public void testDoPost_WithEmptyDiseases() throws ServletException, IOException {
        when(request.getParameter("diseases")).thenReturn("");

        appointmentServlet.doPost(request, response);

        verify(request).getSession();
        verify(response).setAttribute("errorMsg", "Something went wrong on server!");
        verify(response).sendRedirect("user_appointment.jsp");
    }
}