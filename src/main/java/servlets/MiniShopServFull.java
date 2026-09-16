package servlets;

import EJB.MiniShopEJB;
import EJB.MiniShopFull;
import entity.Order;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;

@WebServlet(name = "MiniShopServFull",
            urlPatterns = {"/MiniShopServFull"})
public class MiniShopServFull extends HttpServlet {

    @EJB
    private MiniShopEJB miniShopEJB;

    @EJB
    private MiniShopFull cartEJB;

    protected void processRequest(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String productParam = request.getParameter("product");
        String action = request.getParameter("action");
        Double price = null;
        String error = null;
        Double total = null;
        Order order = null;

        if ("checkout".equals(action)) {
            try {
                List<CartItem> confirmedItems =
                    new ArrayList<>(cartEJB.getCartItems());

                total = cartEJB.getTotal();
                order = miniShopEJB.checkout(total);
                cartEJB.reset();

                request.setAttribute("order", order);
                request.setAttribute("confirmedItems", confirmedItems);
                request.setAttribute("checkoutDone", true);

            } catch (Exception e) {
                error = "Erreur checkout : " + e.getMessage();
            }

        } else if (productParam != null
                   && !productParam.isEmpty()) {
            try {
                Long productId = Long.parseLong(productParam);

                int quantity = 1;
                String qParam = request.getParameter("quantity");
                if (qParam != null && !qParam.isEmpty()) {
                    quantity = Integer.parseInt(qParam);
                    if (quantity < 1) quantity = 1;
                    if (quantity > 10) quantity = 10;
                }

                price = miniShopEJB.getPrice(productId);
                String description =
                    miniShopEJB.getDescription(productId);

                cartEJB.addProduct(productId, description,
                                   price, quantity);
                total = cartEJB.getTotal();

            } catch (Exception e) {
                error = "Erreur : " + e.getMessage();
            }
        } else {
            error = "Aucun produit selectionne.";
        }

        List<CartItem> cartItems = cartEJB.getCartItems();
        total = cartEJB.getTotal();

        request.setAttribute("price", price);
        request.setAttribute("error", error);
        request.setAttribute("total", total);
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("product", productParam);

        request.getRequestDispatcher("newjsp.jsp")
               .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {
        processRequest(req, res);
    }
}