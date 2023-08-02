<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
    
<!DOCTYPE html>
<html>

<head>
  <meta charset="UTF-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.3.0/css/all.min.css">
 <jsp:include page="onlyheader.jsp"></jsp:include>
<link href="../css/leftnav.css" rel='stylesheet' type='text/css' />

  <title>SideBAr</title>
  
  
  
  
<spring:url value="/css/bootstrap.min.css" var="bootstrapmincss" />
<link rel="stylesheet" href="${ bootstrapmincss }">

<spring:url value="../js/bootstrap.min.js" var="bootstrapminjs" />
<script src="${ bootstrapminjs }"></script>

<spring:url value="../js/jquery.min.js" var="jqueryminjs" />
<script src="${ jqueryminjs }"></script>

<spring:url value="../js/jquery-confirm.min.js" var="jqueryconfirmmin" />
<script src="${ jqueryconfirmmin }"></script>

<spring:url value="../js/jquery-ui.min.js" var="jqueryuimin" />
<script src="${ jqueryuimin }"></script>

<spring:url value="../css/jquery-confirm.min.css" var="jqueryconfirmcss" />
<link rel="stylesheet" href="${ jqueryconfirmcss }">

<spring:url value="../css/font-awesome.min.css" var="fontawesome" />
<link rel="stylesheet" href="${ fontawesome }">
  
  
</head>

<body>
  <div class="navigation">
    <ul>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-desktop"></i></span>
          <span class="title" id = "lef">Home</span>
        </a>
      </li>
      <!-- <li>
                <a href="#">
                    <span class="icon"></span>
                    <span class="icon">Home</span>
                </a>
            </li> -->
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-inr"></i></span>
          <span class="title"id = "lef" >Profile</span>
        </a >
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-message"></i></span>
          <span class="title" id = "lef">Messages</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-circle-info"></i></span>
          <span class="title" id = "lef">Help</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-gear"></i></span>
          <span class="title" id = "lef">Settings</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-lock"></i></span>
          <span class="title"id = "lef" >Password</span>
        </a>
      </li>
      <li>
        <a href="#">
          <span class="icon"><i class="fa-solid fa-right-from-bracket"></i></span>
          <span class="title" id = "lef">SignOut</span>
        </a>
      </li>
    </ul>
  </div>

  
</body>
</html>