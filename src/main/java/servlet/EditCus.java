package servlet;

import data.CustomerData;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import model.Customer;
import java.io.IOException;

public class EditCus extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Customer customer = CustomerData.getCustomerById(id);
        request.setAttribute("customer", customer);
        RequestDispatcher rd = request.getRequestDispatcher("customerForm.jsp");
        rd.forward(request, response);
    }
}
