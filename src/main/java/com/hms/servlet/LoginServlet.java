package com.hms.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.dao.UserDAO;
import com.hms.model.Doctor;
import com.hms.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();
        User user = userDAO.validateUser(username, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("role", user.getRole());

            // Role-based redirect
            switch (user.getRole()) {
                case "ADMIN":
                    response.sendRedirect("admin/admin-dashboard.jsp");
                    break;

                case "PATIENT":
                    response.sendRedirect("patient/patient-dashboard.jsp");
                    break;

                case "DOCTOR":
                    // ✅ Fetch doctor details from doctors table
                    DoctorDAO doctorDAO = new DoctorDAO();
                    Doctor doctor = doctorDAO.getDoctorByUserId(user.getUserId());
                    if (doctor != null) {
                        session.setAttribute("doctorId", doctor.getUserId()); // required by doctor-dashboard.jsp
                        response.sendRedirect("DoctorDashboardServlet"); // forward to dashboard servlet
                    } else {
                        // If doctor record not found
                        request.setAttribute("error", "Doctor record not found");
                        request.getRequestDispatcher("login.jsp").forward(request, response);
                    }
                    break;

                default:
                    response.sendRedirect("login.jsp");
                    break;
            }

        } else {
            // Invalid login
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
