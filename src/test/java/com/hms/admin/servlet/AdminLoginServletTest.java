package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        adminLoginServlet = new AdminLoginServlet();
    }

    @Test
    public void testDoPost_AdminLoginSuccess() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin/index.jsp");
        verify(request.getSession()).setAttribute("adminObj", new User());
    }

    @Test
    public void testDoPost_AdminLoginFailure() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("invalid@gmail.com");
        when(request.getParameter("password")).thenReturn("invalid");
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    public void testDoPost_NullEmail() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("password")).thenReturn("admin");
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullPassword() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn(null);
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyEmail() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("");
        when(request.getParameter("password")).thenReturn("admin");
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyPassword() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("");
        when(request.getSession()).thenReturn(new HttpSessionMock());

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    private class HttpSessionMock implements HttpSession {
        @Override
        public Object getAttribute(String name) {
            return null;
        }

        @Override
        public Object getValue(String name) {
            return null;
        }

        @Override
        public String getId() {
            return null;
        }

        @Override
        public long getCreationTime() {
            return 0;
        }

        @Override
        public String getID() {
            return null;
        }

        @Override
        public ServletContext getServletContext() {
            return null;
        }

        @Override
        public void setMaxInactiveInterval(int interval) {

        }

        @Override
        public int getMaxInactiveInterval() {
            return 0;
        }

        @Override
        public void setAttribute(String name, Object value) {

        }

        @Override
        public void removeAttribute(String name) {

        }

        @Override
        public void invalidate() {

        }

        @Override
        public boolean isNew() {
            return false;
        }
    }
}