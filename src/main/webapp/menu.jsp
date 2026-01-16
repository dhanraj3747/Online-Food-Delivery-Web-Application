<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import ="java.util.List,com.tap.model.Menu" %>
    
    
 <!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Menu</title>
  
  
  
   <link rel="Stylesheet" href="men.css">
   
</head>
<body>
  <header>
  
   <div class="menu-header">
    <a href="restaurant" class="back-btn">←</a>
    <h1 style="margin-left:33rem; margin-bottom:3.1rem;"> MENU</h1>
</div>

  
  
  </header>

  <main>
    <section class="menu-grid" aria-label="Menu items">
    
    
    <%
   List<Menu> allMenusByRestaurantId= (List<Menu>) request.getAttribute("allMenusByRestaurantId");
    
	for (Menu menu : allMenusByRestaurantId) {
	%>
		 <!-- 1 -->
      <%-- Menu item card with an "isAvailable" input and visible availability indicator.
     - menu.isAvailable() should return a boolean.
     - The availability value is submitted as a hidden input with the form.
     - The Add to cart button is disabled server-side when not available (no JavaScript). --%>

<article class="card" aria-labelledby="item1-name">
  <figure class="thumb">
    <img class="thumb-img" src="<%=menu.getMenuImageUrl() %>" alt="<%=menu.getMenuName() %>">
  </figure>

  <div class="content">
    <div class="title-row">
      <h2 id="item1-name" class="name"><%=menu.getMenuName() %></h2>
      <div class="price">₹<%=menu.getMenuPrice()%><%=00 %></div>
    </div>
    <h3 class="desc"><%=menu.getMenuDesc() %></h3>

    <div class="meta-row">
      <div class="rating" aria-label="Rating <%=menu.getMenuRatings() %> out of 5">
        <span class="stars">★★★★☆</span>
        <span class="rating-num"><%=menu.getMenuRatings() %></span>
      </div>

      <!-- Visible availability indicator (read-only) -->

    <div class="meta-divider">
    
    

        <!-- Disable the button if the item is not available (server-side) -->
        
        
        
        <form action="cart">
        
       <input type="hidden" name="itemId" value="<%=menu.getMenuId()%>"><br>
        <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>"><br>
         <input type="hidden" name="quantity" value="1"><br>
          <input type="hidden" name="action" value="add"><br>
           <button class="add-button">Add to Cart</button>
       
             
   

   </form>        
        
        
        
        
      
    </div>
  </div>
</article>
		
	<% 
	}
    %>












     

    </section>
  </main>
</body>
</html>