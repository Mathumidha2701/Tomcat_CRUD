package servlet;

import data.CustomerData;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Customer;

import java.io.IOException;

public class AddCus extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            Customer c = new Customer(id, name, email, phone);
            CustomerData.updateCustomer(c);
        } else {
            Customer c = new Customer(0, name, email, phone);
            CustomerData.addCustomer(c);
        }

        response.sendRedirect("view");
    }
}
