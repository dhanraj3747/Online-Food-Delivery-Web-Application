<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.model.Cart,com.tap.model.Cartitem,java.text.NumberFormat,java.util.Locale" %>



<%
    // Retrieve cart and compute total
    Cart cart = (Cart) session.getAttribute("cart");
    double grandTotal = 0.0;
    if (cart != null) {
        try {
            grandTotal = cart.getTotalPrice();
        } catch (Throwable t) {
            if (cart.getItems() != null) {
                for (Cartitem ci : cart.getItems().values()) {
                    grandTotal += ci.getTotalPrice();
                }
            }
        }
    }
    NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("en","IN"));
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>Checkout</title>
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <!-- Optional: link your existing intense stylesheet if present -->
  <link rel="stylesheet" href="cs.css">
 
</head>
<body>
  <div class="checkout-container">
    <h1>Checkout</h1>

    <div class="summary">
      <strong>Order Total:</strong> <span id="order-total"><%= nf.format(grandTotal) %></span>
    </div>

    <form action="checkout">
      <!-- Delivery address -->
      <div class="field">
        <label for="deliveryAddress">Delivery Address</label>
        <textarea id="deliveryAddress" name="address" rows="5" placeholder="Enter full delivery address (house no., street, landmark, city, pincode)" required></textarea>
      </div>

      <!-- Contact phone (recommended) -->
      <div class="field">
        <label for="contactPhone">Contact Phone</label>
        <input id="contactPhone" name="contactPhone" type="tel" pattern="[0-9]{10}" placeholder="10-digit mobile number" required />
        <div class="note">Please provide a reachable phone number for delivery.</div>
      </div>

      <!-- Payment mode -->
     <div class="payment-dropdown">
     <label for="payment">Payment Method</label>
     <select id="payment" required>
      <option value="">Select Payment Method</option>
       <option>UPI</option>
        <option>Credit Card</option>
       <option>Debit Card</option>
       <option>Cash on Delivery</option>
      </select>
   </div>
    </form>

<div class="actions">
  <a href="cart1.jsp" class="btn secondary">Back to Cart</a>
  <a href="placing.html" class="btn secondary">Place a Order</a>
 
</div>

     
    
  
</body>
</html>