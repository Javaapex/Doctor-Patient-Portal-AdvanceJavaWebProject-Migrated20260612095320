package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Log;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/context/path");
    }

    @Test
    public void testDoGet_ContextPathReturned() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(response.getWriter()).append(anyString());
    }

    @Test
    public void testDoGet_NullRequest_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> servlet.doGet(null, response));
    }

    @Test
    public void testDoPost_ForwardsToDoGet() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(response.getWriter()).append(anyString());
    }

    @Test
    public void testDoPost_NullRequest_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> servlet.doPost(null, response));
    }
}