package servlet;
import com.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.*;

import com.model.Product;

@WebServlet("/RemoveServlet")
public class RemoveServlet extends HttpServlet
{
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		int productId = Integer.parseInt(request.getParameter("productId"));

        HttpSession session = request.getSession();
        List<Product> cart = (List<Product>) session.getAttribute("cart");

        if (cart != null) {
            cart.removeIf(p -> p.getId() == productId);
        }

        session.setAttribute("cart", cart);
        response.sendRedirect("cart.jsp");
		
		
	}

}
