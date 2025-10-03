package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

@WebServlet("/RegisterDogServlet")
public class RegisterDogServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegisterDogServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String dogName = request.getParameter("dogName");
        String breed = request.getParameter("breed");
        String age = request.getParameter("age");
        String ownerEmail = request.getParameter("ownerEmail");

        try {
            // Connect to the database
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vetclinic_db?sslMode=DISABLED&serverTimezone=UTC", "db-user", "db-password"); //placeholder

            // Insert the data
            String sql = "INSERT INTO dogs (dogName, breed, age, owner_email) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, dogName);
            stmt.setString(2, breed);
            stmt.setInt(3, Integer.parseInt(age));
            stmt.setString(4, ownerEmail);
            stmt.executeUpdate();

            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send confirmation email
        sendConfirmationEmail(ownerEmail, dogName);

        // Set response type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Output page
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Dog Registered</title></head>");
        out.println("<body style='background-color:#DAA520; color:white; text-align:center;'>");
        out.println("<h2>Dog Registered Successfully!</h2>");
        out.println("<p><strong>Name:</strong> " + dogName + "</p>");
        out.println("<p><strong>Breed:</strong> " + breed + "</p>");
        out.println("<p><strong>Age:</strong> " + age + "</p>");
        out.println("<p><strong>Email:</strong> " + ownerEmail + "</p>");
        out.println("<br><a href='index.jsp' style='color:white;'>Back to Home</a>");
        out.println("</body></html>");
    }

    private void sendConfirmationEmail(String to, String dogName) {
    	//credentials for the sender
    			final String from="your_email@example.com"; //placeholder
    			final String pass="YOUR_16_CHAR_APP_PASSWORD"; //placeholder. create one from email account.

    			// First - create a mail session
    			Properties props = new Properties();

    			props.put("mail.smtp.host", "smtp.gmail.com");
    			props.put("mail.smtp.port", "587");
    			props.put("mail.smtp.auth", "true");
    			props.put("mail.smtp.starttls.enable", "true");
    			props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
    			props.put("mail.debug", "true");  // optional for logging

    			// Create session using app password auth
    			Session session = Session.getDefaultInstance(props, new Authenticator() {
    			    @Override
    			    protected PasswordAuthentication getPasswordAuthentication() {
    			        return new PasswordAuthentication(from, pass);
    			    }
    			});

    			try {
    			    Message message = new MimeMessage(session);
    			    message.setFrom(new InternetAddress(from));
    			    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
    			    message.setSubject("VetCare - Dog Registration Confirmation");
    			    message.setText("Hello,\n\nYour dog \"" + dogName + "\" has been successfully registered at VetClinic.\n\nThank you!");

    			    Transport.send(message);
    			} catch (MessagingException e) {
    			    e.printStackTrace();
    			}
    }
}
