<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
<%@ page import ="java.util.List,com.tap.model.Restaurant" %>

<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Discover Restaurants • FoodWave</title>
  <link rel="icon" type="icons/jpeg" href="icons/food.jpeg">
  
  <!-- Google Font -->
 
  <link rel="stylesheet" href="gen.css">
  
<link rel="stylesheet"
 href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

  
</head>
<body>

  <div class="app">
    <div class="nav">
      <a class="brand" href="restaurant">
        
           <div >
  
 
          <h1>FoodStuDiO</h1>
       
        </div>
      </a>


        <div class="nav-actions">
        <a class="nav-btn primary" href="restaurant">HOME</a>
        <a class="nav-btn primary" href="log.html">SIGIN</a>
          <a class="nav-btn primary" href="Newregister.html">SIGNUP</a>
          <div class="cart">
            <a class="nav-btn primary" href="hscart.jsp" aria-label="View cart">CART
            <span class="sym"></span></a>
          
          </div>
   
        </div>
      </div>
    </div>

    <div class="header">
      <div class="title-block">
        <h2>BRINGING HAPPINESS TO YOUR PLATE</h2>
        <h3>Just Tap, Order, And Enjoy Food Anytime.</h3>
      </div>

     
    </div>

    <div class="chipbar" role="list">
      <div class="chip">🍕 Pizza</div>
      <div class="chip">🍣 Sushi</div>
      <div class="chip">🍔 Burgers</div>
      <div class="chip">🌯 Healthy</div>
      <div class="chip">🔥 New</div>
      <div class="chip">💸 Under $15</div>
      <div class="chip">⭐ Top Rated</div>
    </div>

    <div class="grid" aria-live="polite">
      <!-- 16 restaurant cards (Save button removed) -->
      
      
      <%
      
		List<Restaurant> allrestaurants =  (List<Restaurant> )request.getAttribute("allrestaurants");
      
      
       for(Restaurant restaurant:allrestaurants)
       {
    	
    	
    %> <a href="menu?restaurantId=<%=restaurant.getRestaurantId() %>"> 
    	
    	
    	
    	
    	
    	 <article class="card" aria-labelledby="r1">
           <div class="card-media">
             <img src="<%=restaurant.getRestImageUrl() %>" 
             alt="<%=restaurant.getRestName()%>">
            
           </div>
           
           <div class="card-body">
             <div class="meta">
               <div>
                 <h3 id="r1" class="rname"><%=restaurant.getRestName() %></h3>
               <h3>   <p class="subtitle"><%=restaurant.getRestCuisineType()%></p></h3>
               </div>

                 <div class="rating"><span class="stars">★★★★★</span>
               <!--   <span style="color:#6b7280;font-weight:700;margin-left:6px"> -->
                 <%=
            restaurant.getRestRatings()%></div>
              
             </div>

             <div class="info-row">
           
              <h3> <div class="eta"><%=restaurant.getRestDeliveryTime() %></div></h3>
              <h2><div class="location"><%=restaurant.getRestAddress() %></div></h2>
             </div>

             <div class="card-foot">
                  
               <div style="display:flex;gap:8px">
                 <button class="btn">View menu</button>
               </div>
             </div>
           </div>
         </article>
         
         </a>
    	   
         
         <% 
        
       }
      
      %>
      
      
      
      
      
      
      
      
      
      
      

      
      

  


    <div class="back-grad" aria-hidden="true"></div>
  </div>
  
  
<footer class="footer">
   <p class="copyright-text">&copy; 2026 FoodStudio Limited</p>
  <div class="footer-top">
    <!-- Left Section -->
    <div class="footer-col">
      <h3>Life at FoodStudio</h3>
      <ul>
        <li><a href="#">Explore With FoodStudio</a></li>
        <li><a href="#">FoodStudio News</a></li>
        <li><a href="#">Snackables</a></li>
      </ul>
    </div>

    <!-- Right Section -->
    <div class="footer-col">
      <h3>Social Links</h3>
      <div class="social-icons">
    <a href="#" aria-label="LinkedIn"><i class="fab fa-linkedin-in"></i></a>
    <a href="#" aria-label="YouTube"><i class="fab fa-youtube"></i></a>
    <a href="#" aria-label="Facebook"><i class="fab fa-facebook-f"></i></a>
    <a href="#" aria-label="Twitter"><i class="fab fa-twitter"></i></a>
</div>

    </div>
  </div>

  <hr>

  <div class="footer-bottom">
    <p>For better experience, download the FoodStudio app now</p>

    <div class="store-buttons">
      <img src="https://developer.apple.com/assets/elements/badges/download-on-the-app-store.svg"
           alt="App Store">
      <img src="https://upload.wikimedia.org/wikipedia/commons/7/78/Google_Play_Store_badge_EN.svg"
           alt="Google Play">
    </div>
  </div>

</footer>
  
</body>
</html>
</body>
</html>