import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*; 
import java.sql.ResultSet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;// ⬅️ NEW: Required for database operations
// You would also need a library for password hashing (e.g., Spring Security Crypto, but we'll use a placeholder check for simplicity)

// ... imports ...
// Add: import java.sql.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
       

        String username= req.getParameter("username");
        
        String password = req.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Use java.sql.Connection, not the JDI one
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "Pragya@2004");

            // Adjust placeholder count to match your table
            PreparedStatement st = con.prepareStatement(
                "select * from users where username = ? and password = ?"
            );

            st.setString(1, username);
            st.setString(2, password);
            

            ResultSet rs= st.executeQuery();
            if (rs.next()) {
                res.sendRedirect("dashboard.jsp");
            } else {
                pw.println("Invalid Credentials");
            }

        } catch (Exception e) {
            pw.println(e);
        }
    }
}
