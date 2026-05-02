<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Books</title>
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
    <h2>Books</h2>
    <a class="btn" href="<c:url value='/books/new'/>">+ Add Book</a>
  </div>

  <form class="search-bar" method="get" action="<c:url value='/books'/>">
    <input type="text" name="authorName" placeholder="Filter by author name…" value="${filter}">
    <button class="btn" type="submit">Search</button>
    <a class="btn btn-secondary" href="<c:url value='/books'/>">Reset</a>
  </form>

  <table class="data-table">
    <thead>
      <tr>
        <th>Title</th>
        <th>ISBN</th>
        <th>Year</th>
        <th>Genre</th>
        <th>Author</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="r" items="${rows}">
        <tr>
          <td>${r.title}</td>
          <td>${r.isbn}</td>
          <td>${r.publicationYear}</td>
          <td>${r.genre}</td>
          <td>${r.authorName}</td>
          <td><a class="btn btn-secondary" href="<c:url value='/books/${r.bookId}/edit'/>">Edit</a></td>
        </tr>
      </c:forEach>
      <c:if test="${empty rows}">
        <tr><td colspan="6" style="text-align:center;color:#6b7280;">No books found.</td></tr>
      </c:if>
    </tbody>
  </table>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
