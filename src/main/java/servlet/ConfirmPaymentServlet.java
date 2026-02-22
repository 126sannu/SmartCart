package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/ConfirmPaymentServlet")
public class ConfirmPaymentServlet extends HttpServlet 
{

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		//String paymentMode = request.getParameter("paymentMode");

        //HttpSession session = request.getSession();

        // Generate Random Order ID
        //String orderId = "ORD" + System.currentTimeMillis();

        // Clear cart
        //session.removeAttribute("cart");

        //request.setAttribute("paymentMode", paymentMode);
        //request.setAttribute("orderId", orderId);

        //request.getRequestDispatcher("success.jsp").forward(request, response);
		String paymentMode = request.getParameter("paymentMode");

        HttpSession session = request.getSession();

        // 1️⃣ Generate Order ID
        String orderId = "ORD" + System.currentTimeMillis();

        // 2️⃣ Clear Cart
        session.removeAttribute("cart");

        // 3️⃣ Send Data to success.jsp
        request.setAttribute("paymentMode", paymentMode);
        request.setAttribute("orderId", orderId);

        request.getRequestDispatcher("success.jsp").forward(request, response);
		
	}

}
