package controller;

import dao.SalesDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class MakeSaleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int productId = Integer.parseInt(req.getParameter("productId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        SalesDAO dao = new SalesDAO();
        dao.makeSale(productId, quantity);

        res.sendRedirect("viewSales.jsp");
    }
}
