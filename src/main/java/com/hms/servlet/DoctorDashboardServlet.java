package com.hms.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.model.Doctor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/DoctorDashboardServlet")
public class DoctorDashboardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1️⃣ Handle login POST
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        DoctorDAO dao = new DoctorDAO();
        Doctor doctor = dao.loginDoctor(email, password);

        if (doctor != null) {
            HttpSession session = request.getSession();
            session.setAttribute("doctorId", doctor.getUserId()); // for JSP
            session.setAttribute("role", "DOCTOR");              // access control
            response.sendRedirect(request.getContextPath() + "/DoctorDashboardServlet");
        } else {
            request.setAttribute("error", "Invalid email or password");
            request.getRequestDispatcher("/doctor-login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 2️⃣ Handle dashboard GET
        HttpSession session = request.getSession(false);

        if (session == null || !"DOCTOR".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/doctor-login.jsp");
            return;
        }

        // Forward to dashboard JSP
        request.getRequestDispatcher("/doctor/doctor-dashboard.jsp").forward(request, response);
    }
}
