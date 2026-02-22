package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dao.JDBConnection;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet 
{
	


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		
		//response.setContentType("text/html");
        //PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        System.out.println("Email entered: " + email);
        System.out.println("Password entered: " + password);

        try
        {
        	Class.forName("com.mysql.cj.jdbc.Driver");
       	 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/smartcart","root","root");

            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            //if (rs.next()) {
                //out.println("<h3>Login Successful 🚀 Welcome " + rs.getString("name") + "</h3>");
           // } else {
                //out.println("<h3>Login Failed ❌ Invalid Credentials</h3>");
            //}


            //rs.close();
            //ps.close();
            //con.close();

        //} 
        //catch (Exception e) 
        //{
           /// e.printStackTrace();
            //out.println("Database Error");
        //}
   // }
            if (rs.next()) {

                HttpSession session = request.getSession();
                session.setAttribute("user", rs.getString("name"));

                response.sendRedirect("ProductServlet");

            } else {

                response.sendRedirect("UserLogin.jsp?error=1");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Database Error");
        }
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.sendRedirect("Login.jsp");
	}


}
