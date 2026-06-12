package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    private AdminLogoutServlet servlet;

    @BeforeEach
    public void setup() {
        servlet = new AdminLogoutServlet();
        when(request.getSession()).thenReturn(session);
    }

    @Test
    public void testDoGet_ExistingSession() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn("adminObjValue");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_NoAdminObjInSession() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn(null);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_NullSession() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doGet(request, response));
    }

    @Test
    public void testDoGet_EmptySuccessMessage() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn("adminObjValue");
        when(session.removeAttribute("adminObj")).thenReturn(null);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }
}