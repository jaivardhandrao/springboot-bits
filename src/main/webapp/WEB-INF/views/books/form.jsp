<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>${formTitle}</title>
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
  <div class="page-title"><h2>${formTitle}</h2></div>

  <form:form modelAttribute="book" action="${formAction}" method="post" cssClass="form-card">
    <div class="form-row">
      <label for="title">Title</label>
      <form:input path="title" id="title" />
      <form:errors path="title" cssClass="field-error" element="span" />
    </div>

    <div class="form-row">
      <label for="isbn">ISBN</label>
      <form:input path="isbn" id="isbn" />
      <form:errors path="isbn" cssClass="field-error" element="span" />
    </div>

    <div class="form-row">
      <label for="publicationYear">Publication Year</label>
      <form:input path="publicationYear" id="publicationYear" type="number" />
      <form:errors path="publicationYear" cssClass="field-error" element="span" />
    </div>

    <div class="form-row">
      <label for="genre">Genre</label>
      <form:input path="genre" id="genre" />
      <form:errors path="genre" cssClass="field-error" element="span" />
    </div>

    <div class="form-row">
      <label for="authorId">Author</label>
      <select id="authorId" name="authorId" required>
        <option value="">-- choose --</option>
        <c:forEach var="a" items="${authors}">
          <option value="${a.id}" <c:if test="${selectedAuthorId == a.id}">selected</c:if>>${a.name}</option>
        </c:forEach>
      </select>
    </div>

    <button class="btn" type="submit">Save</button>
    <a class="btn btn-secondary" href="<c:url value='/books'/>">Cancel</a>
  </form:form>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
