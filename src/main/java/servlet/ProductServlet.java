package servlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import com.model.Product;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet 
{
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		java.util.List<Product> list = new ArrayList<>();
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
      	 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/smartcart","root","root");

           PreparedStatement ps = con.prepareStatement("SELECT * FROM products");
           
           ResultSet rs = ps.executeQuery();

           while (rs.next()) {

               Product p = new Product(rs.getInt("id"), rs.getString("name"),rs.getString("description"), rs.getDouble("price"),rs.getString("image_url"));
               
               list.add(p);
               }
           request.setAttribute("products", list);
           request.getSession().setAttribute("products", list);
           rs.close();
           ps.close();
           con.close();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		RequestDispatcher rd=request.getRequestDispatcher("Collection.jsp");
		rd.forward(request, response);

	}

}
