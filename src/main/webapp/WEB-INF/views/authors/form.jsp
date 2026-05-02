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

  <form:form modelAttribute="author" action="${formAction}" method="post" cssClass="form-card">
    <div class="form-row">
      <label for="name">Name</label>
      <form:input path="name" id="name" />
      <form:errors path="name" cssClass="field-error" element="span" />
    </div>

    <div class="form-row">
      <label for="nationality">Nationality</label>
      <form:input path="nationality" id="nationality" />
      <form:errors path="nationality" cssClass="field-error" element="span" />
    </div>

    <button class="btn" type="submit">Save</button>
    <a class="btn btn-secondary" href="<c:url value='/authors'/>">Cancel</a>
  </form:form>
</main>

<footer class="app-footer">Library Management — Spring Boot + JPA + JSP</footer>
</body>
</html>
