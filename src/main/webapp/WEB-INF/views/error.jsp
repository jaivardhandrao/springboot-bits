<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Error</title>
  <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
<header class="app-header">
  <h1>Library Management</h1>
  <nav>
    <a href="<c:url value='/'/>">Home</a>
    <a href="<c:url value='/books'/>">Books</a>
    <a href="<c:url value='/authors'/>">Authors</a>
  </nav>
</header>

<main>
  <div class="page-title"><h2>${errorTitle}</h2></div>
  <div class="flash">${errorMessage}</div>
  <a class="btn btn-secondary" href="<c:url value='/'/>">Back to Home</a>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
