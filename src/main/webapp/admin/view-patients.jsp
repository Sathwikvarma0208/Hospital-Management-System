<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.Patient" %>
<%@ page import="com.hms.dao.PatientDAO" %>

<h2>All Patients</h2>
<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Age</th>
    <th>Gender</th>
    <th>Email</th>
    <th>Phone</th>
</tr>

<%
    PatientDAO dao = new PatientDAO();
    List<Patient> patients = dao.getAllPatients();
    for(Patient p : patients){
%>
<tr>
    <td><%= p.getPatientId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getAge() %></td>
    <td><%= p.getGender() %></td>
    <td><%= p.getEmail() %></td>
    <td><%= p.getPhone() %></td>
</tr>
<% } %>
</table>

<br>
<a href="admin-dashboard.jsp">Back to Dashboard</a>
