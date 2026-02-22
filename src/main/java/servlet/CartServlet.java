package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;


@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet
{
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		int productId = Integer.parseInt(request.getParameter("productId"));

        HttpSession session = request.getSession();

        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        List<Product> products = (List<Product>) session.getAttribute("products"); 
        if (products != null)
        { 
        	boolean found=false;
        	
            //for (Product p : products)
        	for (Product p : cart)
            {
                if (p.getId() == productId)
                {
                	//p.setQuantity(1);
                	p.setQuantity(p.getQuantity()+1);
                	found = true;
                	break;
                	
                    //cart.add(p);  // Add selected product to cart
                    //break;
                }
            }
        	if(!found)
        	{
        		for (Product p : products)
        		{
        			if (p.getId() == productId)
        			{
        				Product newProduct = new Product();
        				newProduct.setId(p.getId());
        				newProduct.setName(p.getName());
        				newProduct.setDescription(p.getDescription()); // ADD THIS
        				newProduct.setPrice(p.getPrice());
        				newProduct.setImageUrl(p.getImageUrl()); // ADD THIS
        				newProduct.setQuantity(1);
        				cart.add(newProduct);
        			   break;
        			}
        		}
        	}
        }

        session.setAttribute("cart", cart);  // Save cart in session
        response.sendRedirect("cart.jsp");   //
		
	}

}
