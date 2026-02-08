<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.Doctor" %>
<%@ page import="com.hms.dao.DoctorDAO" %>
<h2>All Doctors</h2>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Specialization</th><th>Email</th><th>Phone</th></tr>
<% 
	DoctorDAO dao = new DoctorDAO();
	List<Doctor> doctors = dao.getAllDoctors();
    for(Doctor d : doctors){
    	
%>
<tr>
<td><%=d.getDoctorId()%></td>
<td><%=d.getName()%></td>
<td><%=d.getSpecialization()%></td>
<td><%=d.getEmail()%></td>
<td><%=d.getPhone()%></td>
</tr>
<% } %>
</table>
<a href="admin-dashboard.jsp">Back to Dashboard</a>
