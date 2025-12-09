package org.tony.servletjpademo;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.tony.servletjpademo.config.util;
import org.tony.servletjpademo.entities.Student;

import java.io.IOException;

@WebServlet("/registerStudent")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get form data from request
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");

        // Create a new Student object
        Student student = new Student(firstName, lastName, email);
        //Student student = new Student("antony", "kuria", "antonykuria@gmail.com");

        // Get EntityManager and persist student object
        EntityManager entityManager = util.getEntityManagerFactory().createEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        entityManager.close();

        // Redirect to a success page or send a success message
        response.getWriter().write("Student successfully registered!");

        response.sendRedirect("/success.html"); // Redirect to a success page

    }
}
