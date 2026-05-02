<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Authors</title>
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
  <div class="page-title">
    <h2>Authors</h2>
    <a class="btn" href="<c:url value='/authors/new'/>">+ Add Author</a>
  </div>

  <table class="data-table">
    <thead>
      <tr>
        <th>Name</th>
        <th>Nationality</th>
        <th>Number of Books</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="a" items="${authors}">
        <tr>
          <td>${a.name}</td>
          <td>${a.nationality}</td>
          <td>${a.books.size()}</td>
          <td><a class="btn btn-secondary" href="<c:url value='/authors/${a.id}/edit'/>">Edit</a></td>
        </tr>
      </c:forEach>
      <c:if test="${empty authors}">
        <tr><td colspan="4" style="text-align:center;color:#6b7280;">No authors found.</td></tr>
      </c:if>
    </tbody>
  </table>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
