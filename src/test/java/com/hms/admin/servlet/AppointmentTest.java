package com.hms.admin.servlet;

.hms.admin.servlet;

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

@ExtendWith(MockitoExtension.class)
public class AppointmentTest {

    @Mock
    private Appointment appointment;

    @InjectMocks
    private Appointment appointmentInstance;

    @BeforeEach
    void setup() {
        appointmentInstance = new Appointment();
    }

    @Test
    void testDefaultConstructor() {
        Appointment defaultAppointment = new Appointment();
        assertEquals(0, defaultAppointment.getId());
        assertEquals(0, defaultAppointment.getUserId());
        assertEquals("", defaultAppointment.getFullName());
        assertEquals("", defaultAppointment.getGender());
        assertEquals("", defaultAppointment.getAge());
        assertEquals("", defaultAppointment.getAppointmentDate());
        assertEquals("", defaultAppointment.getEmail());
        assertEquals("", defaultAppointment.getPhone());
        assertEquals("", defaultAppointment.getDiseases());
        assertEquals(0, defaultAppointment.getDoctorId());
        assertEquals("", defaultAppointment.getAddress());
        assertEquals("", defaultAppointment.getStatus());
    }

    @Test
    void testConstructorWithAllFields() {
        Appointment appointment = new Appointment(1, 2, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease 1", 3, "Address 1", "Scheduled");
        assertEquals(1, appointment.getId());
        assertEquals(2, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease 1", appointment.getDiseases());
        assertEquals(3, appointment.getDoctorId());
        assertEquals("Address 1", appointment.getAddress());
        assertEquals("Scheduled", appointment.getStatus());
    }

    @Test
    void testConstructorWithSomeFields() {
        Appointment appointment = new Appointment(2, "Jane Doe", "Female", "25", "2022-01-15", "jane@example.com", "9876543210", "Disease 2", 4, "Address 2", "Scheduled");
        assertEquals(0, appointment.getId());
        assertEquals(2, appointment.getUserId());
        assertEquals("Jane Doe", appointment.getFullName());
        assertEquals("Female", appointment.getGender());
        assertEquals("25", appointment.getAge());
        assertEquals("2022-01-15", appointment.getAppointmentDate());
        assertEquals("jane@example.com", appointment.getEmail());
        assertEquals("9876543210", appointment.getPhone());
        assertEquals("Disease 2", appointment.getDiseases());
        assertEquals(4, appointment.getDoctorId());
        assertEquals("Address 2", appointment.getAddress());
        assertEquals("Scheduled", appointment.getStatus());
    }

    @Test
    void testGetId() {
        appointmentInstance.setId(1);
        assertEquals(1, appointmentInstance.getId());
    }

    @Test
    void testSetId() {
        appointmentInstance.setId(2);
        assertEquals(2, appointmentInstance.getId());
    }

    @Test
    void testGetUserId() {
        appointmentInstance.setUserId(1);
        assertEquals(1, appointmentInstance.getUserId());
    }

    @Test
    void testSetUserId() {
        appointmentInstance.setUserId(2);
        assertEquals(2, appointmentInstance.getUserId());
    }

    @Test
    void testGetFullName() {
        appointmentInstance.setFullName("John Doe");
        assertEquals("John Doe", appointmentInstance.getFullName());
    }

    @Test
    void testSetFullName() {
        appointmentInstance.setFullName("Jane Doe");
        assertEquals("Jane Doe", appointmentInstance.getFullName());
    }

    @Test
    void testGetGender() {
        appointmentInstance.setGender("Male");
        assertEquals("Male", appointmentInstance.getGender());
    }

    @Test
    void testSetGender() {
        appointmentInstance.setGender("Female");
        assertEquals("Female", appointmentInstance.getGender());
    }

    @Test
    void testGetAge() {
        appointmentInstance.setAge("30");
        assertEquals("30", appointmentInstance.getAge());
    }

    @Test
    void testSetAge() {
        appointmentInstance.setAge("25");
        assertEquals("25", appointmentInstance.getAge());
    }

    @Test
    void testGetAppointmentDate() {
        appointmentInstance.setAppointmentDate("2022-01-01");
        assertEquals("2022-01-01", appointmentInstance.getAppointmentDate());
    }

    @Test
    void testSetAppointmentDate() {
        appointmentInstance.setAppointmentDate("2022-01-15");
        assertEquals("2022-01-15", appointmentInstance.getAppointmentDate());
    }

    @Test
    void testGetEmail() {
        appointmentInstance.setEmail("john@example.com");
        assertEquals("john@example.com", appointmentInstance.getEmail());
    }

    @Test
    void testSetEmail() {
        appointmentInstance.setEmail("jane@example.com");
        assertEquals("jane@example.com", appointmentInstance.getEmail());
    }

    @Test
    void testGetPhone() {
        appointmentInstance.setPhone("1234567890");
        assertEquals("1234567890", appointmentInstance.getPhone());
    }

    @Test
    void testSetPhone() {
        appointmentInstance.setPhone("9876543210");
        assertEquals("9876543210", appointmentInstance.getPhone());
    }

    @Test
    void testGetDiseases() {
        appointmentInstance.setDiseases("Disease 1");
        assertEquals("Disease 1", appointmentInstance.getDiseases());
    }

    @Test
    void testSetDiseases() {
        appointmentInstance.setDiseases("Disease 2");
        assertEquals("Disease 2", appointmentInstance.getDiseases());
    }

    @Test
    void testGetDoctorId() {
        appointmentInstance.setDoctorId(1);
        assertEquals(1, appointmentInstance.getDoctorId());
    }

    @Test
    void testSetDoctorId() {
        appointmentInstance.setDoctorId(2);
        assertEquals(2, appointmentInstance.getDoctorId());
    }

    @Test
    void testGetAddress() {
        appointmentInstance.setAddress("Address 1");
        assertEquals("Address 1", appointmentInstance.getAddress());
    }

    @Test
    void testSetAddress() {
        appointmentInstance.setAddress("Address 2");
        assertEquals("Address 2", appointmentInstance.getAddress());
    }

    @Test
    void testGetStatus() {
        appointmentInstance.setStatus("Scheduled");
        assertEquals("Scheduled", appointmentInstance.getStatus());
    }

    @Test
    void testSetStatus() {
        appointmentInstance.setStatus("Cancelled");
        assertEquals("Cancelled", appointmentInstance.getStatus());
    }
}