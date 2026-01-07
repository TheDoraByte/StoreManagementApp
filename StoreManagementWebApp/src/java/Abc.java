import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Abc")
public class Abc extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        pw.println("<link rel='stylesheet' type='text/css' href='newcss5.css'>");

        String username = req.getParameter("username");
        
        String password = req.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Use java.sql.Connection, not the JDI one
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "Pragya@2004");

            // Adjust placeholder count to match your table
            PreparedStatement st = con.prepareStatement(
                "INSERT INTO users VALUES(?,?)"
            );

            st.setString(1, username);
            st.setString(2, password);
          

            int row = st.executeUpdate();
            pw.println("<html><body>");
            if (row > 0) {
                pw.println("<h1 align='center'>Insertion Successful!</h1>");
                RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
                rd.include(req,res);
            } else {
                pw.println("<h1 align='center'>Insertion Failed!</h1>");
                
            }

        } catch (Exception e) {
            e.printStackTrace(pw);
        }
        pw.println("</body></html>");
    }
}