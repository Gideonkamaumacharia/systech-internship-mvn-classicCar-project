package com.gideon.jakarta_eeproject;

import java.io.*;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    @PersistenceContext(unitName = "ClassicModelsPU")
    private EntityManager em;

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Classic Models Product Lines</h1>");

        try {
            // "Select p from ProductLine p" is JPQL, not SQL!
            // It refers to your Java class name, not the table name.
            List<ProductLine> lines = em.createQuery("SELECT p FROM ProductLine p", ProductLine.class)
                    .getResultList();

            out.println("<table border='1'><tr><th>Product Line</th><th>Description</th></tr>");
            for (ProductLine line : lines) {
                out.println("<tr>");
                out.println("<td><b>" + line.getProductLine() + "</b></td>");
                out.println("<td>" + line.getTextDescription() + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
        } catch (Exception e) {
            out.println("<p style='color:red'>Error fetching data: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }

        out.println("</body></html>");
    }

    public void destroy() {
    }
}