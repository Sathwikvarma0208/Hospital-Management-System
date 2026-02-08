<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.Appointment" %>
<%@ page import="com.hms.dao.AppointmentDAO" %>
<%@ page import="com.hms.model.Doctor" %>
<%@ page import="com.hms.dao.DoctorDAO" %>

<%
    // ✅ Get doctorId from session
    Integer doctorId = (Integer) session.getAttribute("doctorId");

    // ✅ Session expired or invalid login
    if (doctorId == null) {
        response.sendRedirect(request.getContextPath() + "/doctor-login.jsp");
        return;
    }

    // ✅ Get doctor details
    Doctor doctor = new DoctorDAO().getDoctorByUserId(doctorId);
    if (doctor == null) {
        out.println("<h3>Doctor record not found.</h3>");
        return;
    }

    // ✅ Get appointments
    AppointmentDAO dao = new AppointmentDAO();
    List<Appointment> appointments = dao.getAppointmentsByDoctor(doctor.getDoctorId());
%>

<h2>Doctor Dashboard</h2>
<p>Welcome, <b><%= doctor.getName() %></b></p>

<h3>My Details</h3>
<table border="1">
    <tr><th>Name</th><td><%= doctor.getName() %></td></tr>
    <tr><th>Specialization</th><td><%= doctor.getSpecialization() %></td></tr>
    <tr><th>Email</th><td><%= doctor.getEmail() %></td></tr>
    <tr><th>Phone</th><td><%= doctor.getPhone() %></td></tr>
</table>

<h3>My Appointments</h3>
<table border="1">
    <tr>
        <th>Patient ID</th>
        <th>Date</th>
        <th>Time</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

<%
    if (appointments.isEmpty()) {
%>
    <tr>
        <td colspan="5">No appointments found</td>
    </tr>
<%
    } else {
        for (Appointment a : appointments) {
%>
    <tr>
        <td><%= a.getPatientId() %></td>
        <td><%= a.getAppointmentDate() %></td>
        <td><%= a.getAppointmentTime() %></td>
        <td><%= a.getStatus() %></td>
        <td>
            <% if ("SCHEDULED".equals(a.getStatus())) { %>
                <form action="<%=request.getContextPath()%>/AppointmentServlet" method="post">
                    <input type="hidden" name="action" value="complete">
                    <input type="hidden" name="appointmentId" value="<%= a.getAppointmentId() %>">
                    <input type="submit" value="Complete">
                </form>
            <% } else { %>
                Completed
            <% } %>
        </td>
    </tr>
<%
        }
    }
%>
</table>

<br>
<a href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
