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

  <!-- Google Font -->
 
  <link rel="stylesheet" href="FoodrestaurantStyle.css">
 

  
</head>
<body>

  <div class="app">
    <div class="nav">
      <a class="brand" href="#">
        <div class="logo" aria-hidden="true">
          <!-- simple neutral icon -->
          <svg width="26" height="26" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
            <path d="M8 2v8" stroke="#111" stroke-width="1.4" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M6 2v8" stroke="#111" stroke-width="1.4" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M10 12v9" stroke="#111" stroke-width="1.4" stroke-linecap="round" stroke-linejoin="round"/>
            <path d="M4 17c1 2 4 3 8 3s7-1 8-3" stroke="rgba(0,0,0,0.06)" stroke-width="0.8" />
          </svg>
        </div>
        <div>
          <h1>FoodStuDiO</h1>
          <p>Fresh. Fast. Local.</p>
        </div>
      </a>

      <div class="nav-right">
        <div class="search" role="search" aria-label="Search restaurants">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" style="opacity:.9">
            <path d="M21 21l-4.35-4.35" stroke="currentColor" stroke-width="1.3" stroke-linecap="round"/>
            <circle cx="11" cy="11" r="6" stroke="currentColor" stroke-width="1.3"/>
          </svg>
          <input placeholder="Search restaurants, cuisines or dishes" aria-label="Search" />
        </div>

        <div class="nav-actions">
          <a class="nav-btn" href="foodrestaurant.jsp">Home</a>
          <a class="nav-btn" href="#">Login</a>
          <div class="cart">
            <a class="nav-btn" href="cart1.jsp" aria-label="View cart">Cart</a>
            <div class="badge" aria-hidden="true">3</div>
          </div>
          <a class="nav-btn primary" href="#" aria-label="Profile">Profile</a>
        </div>
      </div>
    </div>

    <div class="header">
      <div class="title-block">
        <h2>Top restaurants near you</h2>
        <p>Curated picks with ETA, cuisine, and ratings — discover what's nearby.</p>
      </div>

      <div class="sort-filter">
        <select class="sort-select" aria-label="Sort restaurants">
          <option>Sort: Recommended</option>
          <option>Rating: High to Low</option>
          <option>ETA: Fastest</option>
          <option>Distance: Near to Far</option>
        </select>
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
      
		List<Restaurant> allrestaurants = (List<Restaurant> )request.getAttribute("allrestaurants");
      
      
       for(Restaurant restaurant:allrestaurants)
       {
    	
    	%>
    	
    	
    	<a href="menu?restaurantId=<%=restaurant.getRestaurantId() %>"> 
    	
    	
    	
    	
    	
    	 <article class="card" aria-labelledby="r1">
           <div class="card-media">
             <img src="<%=restaurant.getRestImageUrl() %>" 
             alt="<%=restaurant.getRestName()%>">
             <div class="badge">Popular</div>
           </div>
           <div class="card-body">
             <div class="meta">
               <div>
                 <h3 id="r1" class="rname"><%=restaurant.getRestName() %></h3>
                 <p class="subtitle"><%=restaurant.getRestCuisineType()%></p>
               </div>
               <div style="text-align:right">
                 <div class="rating"><span class="stars">★★★★★</span><span style="color:#6b7280;font-weight:700;margin-left:6px"><%=
                 restaurant.getRestRatings()%></span></div>
              
               </div>
             </div>

             <div class="info-row">
           
               <div class="eta"><%=restaurant.getRestDeliveryTime() %></div>
               <div class="location"><%=restaurant.getRestAddress() %></div>
             </div>

             <div class="card-foot">
               <div class="muted-small"><%=restaurant.getRestIsAvaialable() %> • </div>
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
      
      
      
      


    <p class="help">Tip: Use the search and chips to refine choices. Cards show ETA, rating, cuisine and location for quick decisions.</p>

    <div class="back-grad" aria-hidden="true"></div>
  </div>
</body>
</html>
</body>
</html>