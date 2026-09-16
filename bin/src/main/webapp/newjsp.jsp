<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    String formattedDate = sdf.format(new Date());
    request.setAttribute("formattedDate", formattedDate);
%>
<!DOCTYPE html>
<html>
  <head>
    <title>My Order</title>
  </head>
  <body>

    <h1>My Order</h1>

    <c:if test="${not empty error}">
      <p style="color:red;">${error}</p>
    </c:if>

    <!-- Confirmation checkout -->
    <c:if test="${checkoutDone}">
      <h2>Commande Confirmee !</h2>
      <p>Order ID : ${order.orderId}</p>
      <p>Date : ${formattedDate}</p>
      <p>Statut : ${order.status}</p>
      <p>Total paye : ${order.total} $</p>

      <h3>Articles commandes :</h3>
      <table border="1">
        <tr>
          <th>ID Produit</th>
          <th>Description</th>
          <th>Prix</th>
          <th>Quantite</th>
          <th>Sous-total</th>
        </tr>
        <c:forEach var="item" items="${confirmedItems}">
          <tr>
            <td>${item.productId}</td>
            <td>${item.description}</td>
            <td>${item.price} $</td>
            <td>${item.quantity}</td>
            <td>${item.subTotal} $</td>
          </tr>
        </c:forEach>
      </table>

      <br>
      <a href="index.html">Continuer les achats</a>
    </c:if>

    <!-- Panier normal -->
    <c:if test="${not checkoutDone}">

      <c:if test="${not empty price}">
        <p>Produit ajoute - Prix : ${price} $</p>
      </c:if>

      <h2>Cart</h2>

      <c:choose>
        <c:when test="${empty cartItems}">
          <p>Le panier est vide.</p>
        </c:when>
        <c:otherwise>
          <table border="1">
            <tr>
              <th>ID Produit</th>
              <th>Description</th>
              <th>Prix unitaire</th>
              <th>Quantite</th>
              <th>Sous-total</th>
            </tr>
            <c:forEach var="item" items="${cartItems}">
              <tr>
                <td>${item.productId}</td>
                <td>${item.description}</td>
                <td>${item.price} $</td>
                <td>${item.quantity}</td>
                <td>${item.subTotal} $</td>
              </tr>
            </c:forEach>
          </table>

          <p>Total : ${total} $</p>

          <form action="MiniShopServFull" method="POST">
            <input type="hidden" name="action" value="checkout"/>
            <button type="submit">Checkout</button>
          </form>

        </c:otherwise>
      </c:choose>

      <br>
      <a href="index.html">Retour</a>

    </c:if>

  </body>
</html>