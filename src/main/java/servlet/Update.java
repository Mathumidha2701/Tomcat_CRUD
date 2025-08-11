package servlet;

import data.CustomerData;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Customer;

import java.io.IOException;

public class Update extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Customer c = CustomerData.getCustomerById(id);
        request.setAttribute("customer", c);
        RequestDispatcher rd = request.getRequestDispatcher("customerForm.jsp");
        rd.forward(request, response);
    }
}
