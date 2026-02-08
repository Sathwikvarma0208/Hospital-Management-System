<%@ page import="java.util.List" %>
<%@ page import="com.hms.model.User" %>
<%@ page import="com.hms.model.Patient" %>
<%@ page import="com.hms.model.Appointment" %>
<%@ page import="com.hms.model.Doctor" %>
<%@ page import="com.hms.dao.PatientDAO" %>
<%@ page import="com.hms.dao.AppointmentDAO" %>
<%@ page import="com.hms.dao.DoctorDAO" %>

<%
    // 1️⃣ Check login
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    // 2️⃣ Get Patient using userId
    PatientDAO patientDAO = new PatientDAO();
    Patient patient = patientDAO.getPatientByUserId(user.getUserId());

    if (patient == null) {
        out.println("<h3>No patient profile found.</h3>");
        return;
    }

    // 3️⃣ Get existing appointments
    AppointmentDAO appointmentDAO = new AppointmentDAO();
    List<Appointment> appointments = appointmentDAO.getAppointmentsByPatient(patient.getPatientId());

    // 4️⃣ Get all doctors (for booking)
    DoctorDAO doctorDAO = new DoctorDAO();
    List<Doctor> doctors = doctorDAO.getAllDoctors();

    // 5️⃣ Extract specializations
    List<String> specializations = new java.util.ArrayList<>();
    for (Doctor d : doctors) {
        if (!specializations.contains(d.getSpecialization())) {
            specializations.add(d.getSpecialization());
        }
    }
%>

<h2>Patient Dashboard</h2>

<h3>Welcome, <%= user.getUsername() %></h3>

<h3>My Profile</h3>
<table border="1">
    <tr><th>Name</th><td><%= patient.getName() %></td></tr>
    <tr><th>Age</th><td><%= patient.getAge() %></td></tr>
    <tr><th>Gender</th><td><%= patient.getGender() %></td></tr>
    <tr><th>Email</th><td><%= patient.getEmail() %></td></tr>
    <tr><th>Phone</th><td><%= patient.getPhone() %></td></tr>
</table>

<h3>Book New Appointment</h3>
<form action="<%=request.getContextPath()%>/BookAppointmentServlet" method="post">
    <input type="hidden" name="patientId" value="<%= patient.getPatientId() %>">

    <div>
        <label for="specialization">Choose Doctor Specialization:</label>
        <select name="specialization" id="specialization" required onchange="filterDoctors()">
            <option value="">-- Select Specialization --</option>
            <%
                for (String spec : specializations) {
            %>
            <option value="<%= spec %>"><%= spec %></option>
            <%
                }
            %>
        </select>
    </div>

    <div>
        <label for="doctorId">Choose Doctor:</label>
        <select name="doctorId" id="doctorId" required>
            <option value="">-- Select Doctor --</option>
            <%
                // all doctors listed, filtering will be done by JS
                for (Doctor d : doctors) {
            %>
            <option value="<%= d.getDoctorId() %>" data-specialization="<%= d.getSpecialization() %>">
                <%= d.getName() %> (<%= d.getSpecialization() %>)
            </option>
            <%
                }
            %>
        </select>
    </div>

    <div>
        <label for="date">Select Date:</label>
        <input type="date" name="date" id="date" required min="<%= java.time.LocalDate.now() %>">
    </div>

    <div>
        <label for="time">Select Time:</label>
        <input type="time" name="time" id="time" required>
    </div>

    <button type="submit">Book Appointment</button>
</form>

<h3>My Appointments</h3>
<table border="1">
<tr>
    <th>Date</th>
    <th>Time</th>
    <th>Doctor</th>
    <th>Status</th>
</tr>
<%
    for (Appointment a : appointments) {
        Doctor doc = doctorDAO.getDoctorByUserId(a.getDoctorId());
%>
<tr>
    <td><%= a.getAppointmentDate() %></td>
    <td><%= a.getAppointmentTime() %></td>
    <td><%= doc != null ? doc.getName() : "Unknown" %></td>
    <td><%= a.getStatus() %></td>
</tr>
<%
    }
%>
</table>

<br>
<a href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>

<script>
    // Filter doctors dropdown based on selected specialization
    function filterDoctors() {
        var spec = document.getElementById('specialization').value;
        var doctorSelect = document.getElementById('doctorId');
        for (var i = 0; i < doctorSelect.options.length; i++) {
            var option = doctorSelect.options[i];
            if (!spec || option.getAttribute('data-specialization') === spec) {
                option.style.display = '';
            } else {
                option.style.display = 'none';
            }
        }
        doctorSelect.value = '';
    }
</script>
