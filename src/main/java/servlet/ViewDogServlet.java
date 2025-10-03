package servlet;

import bean.Dog;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/ViewDogServlet")
public class ViewDogServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Dog> dogList = new ArrayList<>();

        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(
            		 "jdbc:mysql://localhost:3306/vetclinic_db?sslMode=DISABLED&serverTimezone=UTC", "db-user", "db-password"); //placeholder

            // SQL query
            String sql = "SELECT dogName, breed, age, owner_email FROM dogs";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // Wrap each record in Dog bean
            while (rs.next()) {
                Dog dog = new Dog();
                dog.setdogName(rs.getString("dogName"));
                dog.setBreed(rs.getString("breed"));
                dog.setAge(rs.getInt("age"));
                dog.setowner_email(rs.getString("owner_email"));
                dogList.add(dog);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Set list in request and forward to JSP
        request.setAttribute("dogList", dogList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("viewDogs.jsp");
        dispatcher.forward(request, response);
    }

    // Optional if POST is ever used
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}