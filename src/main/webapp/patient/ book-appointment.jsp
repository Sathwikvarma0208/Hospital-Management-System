<%@ page import="com.hms.model.User" %>
<%@ page import="com.hms.model.Doctor" %>
<%@ page import="com.hms.model.Appointment" %>
<%@ page import="com.hms.dao.DoctorDAO" %>
<%@ page import="com.hms.dao.AppointmentDAO" %>
<%@ page import="java.util.List" %>

<h3>My Appointments</h3>

<table border="1">
<tr>
    <th>Date</th>
    <th>Time</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
User user = (User) session.getAttribute("user");

if (user != null && "DOCTOR".equals(user.getRole())) {

    Doctor doctor = new DoctorDAO().getDoctorByUserId(user.getUserId());

    if (doctor != null) {

        List<Appointment> list =
            new AppointmentDAO().getAppointmentsByDoctor(doctor.getDoctorId());

        for (Appointment a : list) {
%>
<tr>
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
}
%>
</table>
