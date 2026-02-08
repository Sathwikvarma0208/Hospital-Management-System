<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.User" %>
<%@ page import="com.hms.model.Patient" %>
<%@ page import="com.hms.dao.UserDAO" %>
<%@ page import="com.hms.dao.PatientDAO" %>

<h2>Add Patient</h2>

<form action="<%=request.getContextPath()%>/AddPatientServlet" method="post">

    Name: <input type="text" name="name" required><br><br>
    Age: <input type="number" name="age" required><br><br>

    Gender:
    <select name="gender" required>
        <option value="">Select</option>
        <option value="Male">Male</option>
        <option value="Female">Female</option>
    </select><br><br>

    Email: <input type="email" name="email" required><br><br>
    Phone: <input type="text" name="phone" required><br><br>
    Address: <input type="text" name="address" required><br><br>

    User:
    <select name="userId" required>
        <option value="">Select User</option>

        <%
            List<User> users = UserDAO.getAllPatientUsers();
            List<Patient> patients = PatientDAO.getAllPatients();

            for(User u : users){
                boolean assigned = false;
                for(Patient p : patients){
                    if(p.getUserId() == u.getUserId()){
                        assigned = true;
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

    <input type="submit" value="Add Patient">
</form>

<br>
<a href="admin-dashboard.jsp">Back to Dashboard</a>
