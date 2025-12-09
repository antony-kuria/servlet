package org.tony.servletjpademo.servlets;

import jakarta.persistence.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.tony.servletjpademo.config.util;
import org.tony.servletjpademo.entities.Student;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/showStudents")
public class ShowStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response type to HTML
        response.setContentType("text/html");

        // Create EntityManager
        EntityManager entityManager = util.getEntityManagerFactory().createEntityManager();

        // Querying the database using JPA to fetch the list of students
        List<Student> students = null;
        try {
            // Create a query to retrieve all students
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s", Student.class);
            students = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<p>Error retrieving data from database.</p>");
            return;
        }

        // Prepare the HTML response
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Students List</title>");
        out.println("<style>");
        out.println("table { width: 100%; border-collapse: collapse; }");
        out.println("th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }");
        out.println("th { background-color: #4CAF50; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>List of Students</h1>");

        // Step 4: Display the data in a table
        out.println("<table>");
        out.println("<tr><th>ID</th><th>First Name</th><th>Last Name</th><th>Email</th></tr>");

        for (Student student : students) {
            out.println("<tr>");
            out.println("<td>" + student.getId() + "</td>");
            out.println("<td>" + student.getFirstName() + "</td>");
            out.println("<td>" + student.getLastName() + "</td>");
            out.println("<td>" + student.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
}

