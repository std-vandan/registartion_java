package registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String ageStr = request.getParameter("age");
        String gender = request.getParameter("gender");
        String city = request.getParameter("city");

        // Validation
        if (name == null || name.isEmpty() ||
            address == null || address.isEmpty() ||
            ageStr == null || ageStr.isEmpty() ||
            gender == null ||
            city == null || city.isEmpty()) {

            request.setAttribute("error", "All fields are mandatory!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        int age = Integer.parseInt(ageStr);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/userdb", "root", "root");

            String sql = "INSERT INTO registration_user(name,address,age,gender,city) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setString(5, city);

            ps.executeUpdate();

            con.close();

            response.sendRedirect("success.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database Error!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
