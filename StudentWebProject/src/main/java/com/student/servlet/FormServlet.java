
package com.student.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/FormServlet")
public class FormServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("studentName");

        String email = request.getParameter("studentEmail");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h2>Student Details Submitted Successfully!</h2>");
        out.println("My name is " + name);
        out.println("<br>My email is " + email);

    }
}
