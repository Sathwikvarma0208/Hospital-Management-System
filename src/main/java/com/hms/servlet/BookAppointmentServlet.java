package com.hms.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.model.Appointment;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/AppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String action = req.getParameter("action");

        AppointmentDAO dao = new AppointmentDAO();

        // ✅ BOOK APPOINTMENT
        if ("book".equals(action)) {

            Appointment a = new Appointment();
            a.setDoctorId(Integer.parseInt(req.getParameter("doctorId")));
            a.setPatientId(Integer.parseInt(req.getParameter("patientId")));
            a.setAppointmentDate(LocalDate.parse(req.getParameter("date")));
            a.setAppointmentTime(req.getParameter("time"));
            a.setStatus("SCHEDULED");

            dao.addAppointment(a);
            res.sendRedirect("patient/patient-dashboard.jsp");
        }

        // ✅ COMPLETE APPOINTMENT
        else if ("complete".equals(action)) {

            int appointmentId =
                Integer.parseInt(req.getParameter("appointmentId"));

            dao.markCompleted(appointmentId);
            res.sendRedirect("DoctorDashboardServlet");
        }
    }
}
