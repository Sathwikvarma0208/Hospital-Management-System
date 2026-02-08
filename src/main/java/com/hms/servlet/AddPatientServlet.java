package com.hms.servlet;

import com.hms.dao.PatientDAO;
import com.hms.model.Patient;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/AddPatientServlet")
public class AddPatientServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Patient patient = new Patient();
        patient.setName(request.getParameter("name"));
        patient.setAge(Integer.parseInt(request.getParameter("age")));
        patient.setGender(request.getParameter("gender"));
        patient.setEmail(request.getParameter("email"));
        patient.setPhone(request.getParameter("phone"));
        patient.setUserId(Integer.parseInt(request.getParameter("userId")));

        PatientDAO dao = new PatientDAO();
        dao.addPatient(patient);

        
        response.sendRedirect(request.getContextPath() + "/admin/admin-dashboard.jsp");

    }
}
