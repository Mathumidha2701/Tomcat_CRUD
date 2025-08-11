package servlet;

import data.CustomerData;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Customer;

import java.io.IOException;
import java.util.List;

public class ViewCus extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Customer> list = CustomerData.getAllCustomers();
        request.setAttribute("customers", list);
        RequestDispatcher rd = request.getRequestDispatcher("viewCustomers.jsp");
        rd.forward(request, response);
    }
}
