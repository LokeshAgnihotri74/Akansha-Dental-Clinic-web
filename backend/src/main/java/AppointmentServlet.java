package backend.src.main.java;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bookAppointment")
public class AppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // TODO: Yahan clinic/doctor ki email aur app password daalein
    private static final String CLINIC_EMAIL = "akanshadentalclinic@gmail.com"; 
    private static final String CLINIC_PASSWORD = "your_gmail_app_password"; // Google account se banaya hua 16-digit App Password

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. Front-end se saare parameters exact name se fetch karna
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String date = request.getParameter("date");
        String checkupType = request.getParameter("checkupType");
        String time = request.getParameter("time");
        String sourceInfo = request.getParameter("sourceInfo");

        String fullName = firstName + " " + lastName;
        boolean isSaved = false;

        try {
            // 2. DBConnection se connect karke data save karna
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO appointments (first_name, last_name, phone, email, appointment_date, checkup_type, appointment_time, source_info) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setString(5, date);
            ps.setString(6, checkupType);
            ps.setString(7, time);
            ps.setString(8, sourceInfo);

            int row = ps.executeUpdate();
            if (row > 0) {
                isSaved = true;
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Database Error: " + e.getMessage());
            return;
        }

        // 3. Agar database me entry ho gayi, toh dono ko email bhej do
        if (isSaved) {
            String patientSubject = "Appointment Confirmed - Dr. Akansha Dental Clinic";
            String patientBody = "Dear " + fullName + ",\n\n"
                    + "Welcome to Dr. Akansha Dental Clinic! Thank you for trusting us with your smile.\n"
                    + "Your appointment has been successfully booked.\n\n"
                    + "--- Appointment Details ---\n"
                    + "Date: " + date + "\n"
                    + "Time: " + time + "\n"
                    + "Treatment: " + checkupType + "\n\n"
                    + "Our team will contact you shortly if any adjustments are needed.\n\n"
                    + "Warm Regards,\nDr. Akansha Dental Clinic";

            String doctorSubject = "Alert: New Appointment Booked!";
            String doctorBody = "Hello Doctor,\n\nA new appointment has been scheduled:\n\n"
                    + "Patient Name: " + fullName + "\n"
                    + "Phone Number: " + phone + "\n"
                    + "Email: " + email + "\n"
                    + "Date & Time: " + date + " at " + time + "\n"
                    + "Requested Treatment: " + checkupType + "\n"
                    + "Source Info: " + sourceInfo + "\n\n"
                    + "Please update your schedule accordingly.";

            // Email Triggers
            sendEmailAlert(email, patientSubject, patientBody); 
            sendEmailAlert(CLINIC_EMAIL, doctorSubject, doctorBody); 

            // Success redirect
            response.sendRedirect("appointment.html?status=success");
        } else {
            response.sendRedirect("appointment.html?status=failed");
        }
    }

    private void sendEmailAlert(String toEmail, String subject, String body) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(CLINIC_EMAIL, CLINIC_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(CLINIC_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
            System.out.println("Email successfully delivered to: " + toEmail);
        } catch (Exception e) {
            System.out.println("Could not send email to: " + toEmail);
            e.printStackTrace();
        }
    }
}