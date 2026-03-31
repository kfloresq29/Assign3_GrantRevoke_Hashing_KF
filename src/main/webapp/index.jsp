<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration Page</title>

<script>
    // Function to check if passwords match
    function checkPasswords() {
        var p1 = document.getElementById("password").value;
        var p2 = document.getElementById("retypePassword").value;

        if (p1 !== p2) {
            document.getElementById("retypePassword").setCustomValidity("Enter correct password");
        } else {
            document.getElementById("retypePassword").setCustomValidity("");
        }
    }
</script>

</head>
<body>

<div align="center">
    <h1>Registration Page</h1>
    
    <!-- Form points to RegisterServlet (Three-layered architecture) -->
    <form action="<%=request.getContextPath()%>/RegisterServlet" method="post">

        <table style="width:80%">

            <!-- UserName: required -->
            <tr>
                <td>UserName</td>
                <td>
                    <input type="text" name="username" required />
                </td>
            </tr>

            <!-- Password: required (will be hashed with MD5) -->
            <tr>
                <td>Password</td>
                <td>
                    <input type="password" id="password" name="password" required oninput="checkPasswords()" />
                </td>
            </tr>

            <!-- ReType Password (NOT stored in DB, only UI validation) -->
            <tr>
                <td>ReType Password</td>
                <td>
                    <input type="password" id="retypePassword" required oninput="checkPasswords()" />
                </td>
            </tr>

            <!-- Mobile Number: required, 7 to 15 digits -->
            <tr>
                <td>Mobile Number</td>
                <td>
                    <input type="text" name="mobile" pattern="[0-9]{7,15}" required />
                </td>
            </tr>

            <!-- Email Id: required, valid email -->
            <tr>
                <td>Email Id</td>
                <td>
                    <input type="email" name="email" required />
                </td>
            </tr>

        </table>

        <br/>
        <input type="submit" value="Submit" />

    </form>
    
    <!-- Show error messages if any -->
    <% 
        String error = request.getParameter("error");
        if (error != null) {
            if (error.equals("duplicate")) {
                out.println("<p style='color:red;'>Error: Username already exists!</p>");
            } else if (error.equals("blank")) {
                out.println("<p style='color:red;'>Error: All fields are required!</p>");
            } else if (error.equals("insert")) {
                out.println("<p style='color:red;'>Error: Failed to insert data!</p>");
            } else if (error.equals("server")) {
                out.println("<p style='color:red;'>Error: Server error occurred!</p>");
            }
        }
    %>

</div>

</body>
</html>
