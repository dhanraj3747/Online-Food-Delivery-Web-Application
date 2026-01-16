<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>


<style>


/* ---------- Page Background ---------- */
body {
    min-height: 80vh;
    background: linear-gradient(
        135deg,
        
        #e6683c 10%,
        #dc2743 20%,
        #cc2366 30%,
        #FFFFFF 100%
    );
    display: flex;
    flex-direction: column;
    align-items: center;
    padding: 70px 30px;
}



/* ---------- Empty Cart ---------- */
.img {
    width: 280px;
    margin-top: 45px;
    border-radius:4rem;
}

.empty {
    margin-top: 22px;
    font-size: 32px;
    font-weight: 900;
    color: #ffffff;
    text-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
}

.empty1 {
    margin-top: 14px;
}

.empty1 a {
    color: #ffffff;
    font-size: 22px;
    font-weight: 800;
    text-decoration: underline;
}


.add-btn a {
    display: inline-block;
    padding: 16px 36px;
    background: linear-gradient(
        135deg,
        #f09433 0%,
        #dc2743 40%,
        #bc1888 70%,
        #FFFFFF 100%
    );
    color: #fff;
    border-radius: 145px;
    text-decoration: none;
    font-weight: 800;
    font-size: 29px;
    transition: 0.3s;
    
    }
    
</style>
<body>


	
		 	<img Class="img" src="images/cart22.jpeg" >
		 	<h1 class="empty "> Your Cart is Empty</h1>
		 	
		 	<div class="add-btn">
		 	<a href="restaurant">
		 	ADD ITEMS</a>
		 	</div>
		 	


</body>
</html>