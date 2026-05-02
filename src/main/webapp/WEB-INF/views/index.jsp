<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Library Management</title>
  <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
<header class="app-header">
  <h1>Library Management</h1>
  <nav>
    <a href="<c:url value='/'/>">Home</a>
    <a href="<c:url value='/books'/>">Books</a>
    <a href="<c:url value='/authors'/>">Authors</a>
    <a href="<c:url value='/h2-console'/>" target="_blank">H2 Console</a>
  </nav>
</header>

<main>
  <div class="page-title">
    <h2>Dashboard</h2>
  </div>

  <div class="cards">
    <div class="card">
      <h3>Total Books</h3>
      <p class="metric">${totalBooks}</p>
    </div>
    <div class="card">
      <h3>Total Authors</h3>
      <p class="metric">${totalAuthors}</p>
    </div>
  </div>

  <div class="page-title">
    <h2>Books with their Authors (INNER JOIN)</h2>
    <a class="btn" href="<c:url value='/books/new'/>">Add Book</a>
  </div>

  <table class="data-table">
    <thead>
      <tr>
        <th>Title</th>
        <th>ISBN</th>
        <th>Year</th>
        <th>Genre</th>
        <th>Author</th>
        <th>Nationality</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="r" items="${joined}">
        <tr>
          <td>${r.title}</td>
          <td>${r.isbn}</td>
          <td>${r.publicationYear}</td>
          <td>${r.genre}</td>
          <td>${r.authorName}</td>
          <td>${r.nationality}</td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
