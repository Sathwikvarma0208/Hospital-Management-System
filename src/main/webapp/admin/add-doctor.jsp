<a href="admin-dashboard.jsp">Back to Dashboard</a>
<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.User" %>
<%@ page import="com.hms.model.Doctor" %>
<%@ page import="com.hms.dao.UserDAO" %>
<%@ page import="com.hms.dao.DoctorDAO" %>

<h2>Add Doctor</h2>

<form action="<%=request.getContextPath()%>/AddDoctorServlet" method="post">

    Name: <input type="text" name="name" required><br><br>
    
    Specialization: <input type="text" name="specialization" required><br><br>
    
    Email: <input type="email" name="email" required><br><br>
    
    Phone: <input type="text" name="phone" required><br><br>

    <!-- Dropdown for Users with role DOCTOR (only unassigned users) -->
    User: 
    <select name="userId" required>
        <option value="">Select User</option>
        <%
            List<User> users = UserDAO.getAllDoctorUsers();   // all doctor users
            List<Doctor> doctors = new DoctorDAO().getAllDoctors(); // all existing doctor records
            
            for(User u : users){
                boolean assigned = false;
                for(Doctor d : doctors){
                    if(d.getUserId() == u.getUserId()){
                        assigned = true; // this user already has a doctor record
                        break;
                    }
                }
                if(!assigned){
        %>
                    <option value="<%=u.getUserId()%>"><%=u.getUsername()%></option>
        <%
                }
            }
        %>
    </select><br><br>

    <input type="submit" value="Add Doctor">
</form>

<br>
<a href="admin-dashboard.jsp">Back to Dashboard</a>
