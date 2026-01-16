<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart,com.tap.model.Cartitem,java.util.Map" %>



<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    
    <link rel="Stylesheet" href="sty.css">

<style>


</style>

</head>
<body>

<div class="cart-wrapper">

<h1 class="title">Your Cart</h1>

</div>

<%

Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId= (Integer) session.getAttribute("oldrestaurantId");




if (cart != null  && !cart.getItems().isEmpty()) {
	
	for(Cartitem item :cart.getItems().values())
	{
		
		%>
	
			
			
			<div class="cart-card">
			
				<div class="item-info">
			
					<h3 class="item-info" > <%= item.getName() %></h3>
			
			
					<h3> 
						Price:₹<%= item.getPrice() %>0</h3>
						
						<h3 > 
						Total: ₹<%= item.getTotalPrice() %>0</h3>
			
					
		
			
		<div class="qty-controls">
		
		
		
		 <form action ="cart" >
		 
		 	<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
		 	<input type="hidden" name="action" value="update">
		 	<input type="hidden" name="restaurantId" value="<%=restaurantId%>">
		 	<input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
		 	<button class="qty-btn">+</button>
		 	</form>
		 	
		 	<h3  class="cart-items-details"><%= item.getQuantity() %></h3>
		 			
		
		 <form action ="cart" >
		 
		 	<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
		 	<input type="hidden" name="action" value="update">
		 	<input type="hidden" name="restaurantId" value="<%=restaurantId %>">
		 	<input type="hidden" name="quantity" value="<%= item.getQuantity()-1%>">
		 	<button class="qty-btn" <% if  (item.getQuantity() == 1)  { %>
		 	disabled <%}  %>> - </button>
		 	</form>
		 	
		 	</div>
		 	
		 	</div>
		 	
		 	<form action ="cart">
		 	<input type ="hidden" name = "itemId"  value="<%= item.getItemId() %>">
		 	<input type="hidden" name="restaurantId" value ="<%=restaurantId%>"> 
		 	<input type="hidden" name="action" value="remove">
		 	<button class="remove-btn"> Remove</button>
		 	</form>
		 	
		 	</div>
		 	
		 	
		 	
		 	
		 	<%
		 	}
%>
		 	
		 	<div class="grand-total">
		 	Grand Total :₹<%=cart.getTotalPrice() %>0
		 	</div>
		 	
		 	
		 	
		 
		 	<%
		 	}else{
		 	%>
		 	
		 	<img Class="img" src="images/cart22.jpeg" >
		 	<h1 class="empty "> Your Cart is Empty</h1>
		 	
		 	<div class="add-btn">
		 	<a href="restaurant">
		 	ADD ITEMS</a>
		 	</div>
		 	
		 	
		 	
		 	<%
		 	}
		 	%>
		 	<% 
		 	if(session.getAttribute("cart") !=null){
		 	
		 	%>
		 	
		 	
		
		 	
		 	<form action ="checkout.jsp">
		 	
	         <a class= "checkout" href="checkout.jsp">Proceed to Checkout </a>	 	
		 	
		 
		 	</form>
		 	
		
		 	<%
		 	}
		 	%>
		 	
		 	<div class="add-more">
		 	<a href="menu?restaurantId=<%=session.getAttribute("oldrestaurantId") %>"
		 	class="add-btn"> ADD MORE ITEMs</a>
		 	</div>
		 
		 
		


</body>
</html>