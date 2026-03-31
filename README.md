Assignement 3-5% -- Hashing with Grant and Revoke Permissions. 

📋 Project Description
This project demonstrates:

-User registration form with 4 basic fields
-MD5 password hashing before database storage
-CRUD operations using PreparedStatement
-MySQL user with limited permissions (SELECT and INSERT only)
-Data retrieval from SQL database

🛠️ Technologies

-Java Servlets (Jakarta EE)
-JSP (JavaServer Pages)
-MySQL 8.0+
-Apache Tomcat 10.1
-Eclipse IDE
-MD5 Hashing


📁 Project Structure
Assign3_GrantRevoke_Hashing_KF/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── assign3/
│       │           ├── FirstServlet.java          # Handles registration & CRUD
│       │           ├── SecondServlet.java         # Displays users from SQL
│       │           └── Md5HashingClass.java       # MD5 hashing utility
│       └── webapp/
│           ├── index.jsp                          # Registration form
│           ├── dashboard.jsp                      # Success page with hash
│           └── WEB-INF/
│               └── lib/
│                   └── mysql-connector-j-8.0.33.jar


📖 How to Use
Register a New User

1.- Go to http://localhost:8080/Assign3_GrantRevoke_Hashing_KF/index.jsp
2.- Fill in the form:
-UserName: john
-Password: test123
-ReType Password: test123
-Mobile Number: 1234567890
-Email: john@test.com

3.- Click Submit
4.-Success page shows:

- Username stored
-MD5 hash: cc03e747a6afbbcbf8be7668acfebee5

View All Registered Users

1.- Click "View All Registered Users"
2.- See table with all users retrieved from SQL database
3.- Shows: ID, Username, Mobile, Email, Password Hash (MD5)
