package com.hms.dao;

import com.hms.model.Appointment;
import com.hms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // 1️⃣ Book appointment
    public boolean addAppointment(Appointment appt) {

        String sql = "INSERT INTO appointments " +
                     "(doctor_id, patient_id, appointment_date, appointment_time, status) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, appt.getDoctorId());
            ps.setInt(2, appt.getPatientId());
            ps.setDate(3, java.sql.Date.valueOf(appt.getAppointmentDate()));
            ps.setString(4, appt.getAppointmentTime());
            ps.setString(5, appt.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2️⃣ Doctor dashboard – get appointments
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {

        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE doctor_id = ? ORDER BY appointment_date";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment appt = new Appointment();
                appt.setAppointmentId(rs.getInt("appointment_id"));
                appt.setDoctorId(rs.getInt("doctor_id"));
                appt.setPatientId(rs.getInt("patient_id"));
                appt.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                appt.setAppointmentTime(rs.getString("appointment_time"));
                appt.setStatus(rs.getString("status"));

                list.add(appt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3️⃣ Patient dashboard – get appointments
    public List<Appointment> getAppointmentsByPatient(int patientId) {

        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id = ? ORDER BY appointment_date";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment appt = new Appointment();
                appt.setAppointmentId(rs.getInt("appointment_id"));
                appt.setDoctorId(rs.getInt("doctor_id"));
                appt.setPatientId(rs.getInt("patient_id"));
                appt.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                appt.setAppointmentTime(rs.getString("appointment_time"));
                appt.setStatus(rs.getString("status"));

                list.add(appt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 4️⃣ Update appointment status (USED BY DOCTOR)
    public boolean updateAppointmentStatus(int appointmentId, String status) {

        String sql = "UPDATE appointments SET status = ? WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, appointmentId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
 // 4️⃣ Mark appointment as completed
    public boolean markCompleted(int appointmentId) {

        String sql = "UPDATE appointments SET status = 'COMPLETED' WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, appointmentId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

		
	

}
