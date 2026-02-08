package com.hms.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.model.Doctor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/AddDoctorServlet")
public class AddDoctorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Doctor doctor = new Doctor();
        doctor.setName(request.getParameter("name"));
        doctor.setSpecialization(request.getParameter("specialization"));
        doctor.setEmail(request.getParameter("email"));
        doctor.setPhone(request.getParameter("phone"));
        doctor.setUserId(Integer.parseInt(request.getParameter("userId")));

        DoctorDAO dao = new DoctorDAO();
        dao.addDoctor(doctor);

        response.sendRedirect(request.getContextPath() + "/admin/admin-dashboard.jsp");

    }
}
