package servlet;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.dao.JDBConnection;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet 
{
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	
	{
		String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        
        try
        {
        	Connection con=JDBConnection.getConnection();
			PreparedStatement ps= con.prepareStatement( "insert into users(name,email,password) values(?,?,?)");
			   ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, password);
	            int rows = ps.executeUpdate();

	            ps.close();
	            con.close();

	            if (rows > 0) {
	            	response.sendRedirect(request.getContextPath() + "/UserRegister.jsp?success=1");
	            } 
	            else 
	            {
	                response.getWriter().println("Registration Failed ❌");
	            }

	        } catch (Exception e) 
        {
	            e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());

	           //// ps.executeUpdate();

	            //response.getWriter().println("Registration Successful 🚀");
	            
	            //ps.close();
	            //con.close();

		//}
        //catch
        //{
			
			
		//}
        }
        }
	
	}


