package com.assign3.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.assign3.dao.RegisterDao;

/**
 * ViewUsersServlet - Displays all registered users from SQL database
 * Uses DAO layer to retrieve data*/
@WebServlet("/ViewUsersServlet")
public class ViewUsersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // DAO instance
    private RegisterDao dao;

    /**
     * Default constructor
     */
    public ViewUsersServlet() {
        super();
        this.dao = new RegisterDao();
    }

    /**
     * doGet method - displays all users retrieved from SQL database
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // Get username from session
            HttpSession session = request.getSession(false);
            String userName = "";
            if (session != null) {
                userName = (String) session.getAttribute("user");
            }

            out.println("<html>");
            out.println("<body>");
            out.println("<h2>All Registered Users (Retrieved from SQL)</h2>");
            
            if (userName != null && !userName.isEmpty()) {
                out.println("<p>Last registered user: <b>" + userName + "</b></p>");
            }

            // Display all records in a table
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Mobile</th>");
            out.println("<th>Email</th>");
            out.println("<th>Password Hash (MD5)</th>");
            out.println("</tr>");

            // Use DAO to retrieve data from SQL
            ResultSet rs = dao.selectAllUsers();

            boolean hasData = false;
            
            // Display each row retrieved from SQL
            while (rs.next()) {
                hasData = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("username") + "</td>");
                out.println("<td>" + rs.getString("mobile") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("password_hash") + "</td>");
                out.println("</tr>");
            }
            
            if (!hasData) {
                out.println("<tr>");
                out.println("<td colspan='5'>(No users registered yet)</td>");
                out.println("</tr>");
            }

            // Close ResultSet
            rs.close();

            out.println("</table>");
            out.println("<br/>");
            out.println("<a href='index.jsp'>Register New User</a>");
            out.println("</body>");
            out.println("</html>");

            out.close();

        } catch (SQLException e) {
            out.println("<h2>Error: Cannot retrieve data from SQL</h2>");
            out.println("<p style='color:red;'>Details: " + e.getMessage() + "</p>");
            out.println("<a href='index.jsp'>Go Back</a>");
            e.printStackTrace();
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            out.println("<a href='index.jsp'>Go Back</a>");
            e.printStackTrace();
        }
    }

    /**
     * doPost method - calls doGet
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
