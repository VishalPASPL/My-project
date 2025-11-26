<html>
<head><title>Result</title></head>
<body>
<h2>Registration Successful</h2>
<p><b>Name:</b> <%= request.getParameter("name") %></p>
<p><b>Email:</b> <%= request.getParameter("email") %></p>
<p><b>Course:</b> <%= request.getParameter("course") %></p>
<a href="index.jsp">Back</a>
</body>
</html>
