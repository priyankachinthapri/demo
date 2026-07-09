<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html id="error">
    <head>
        <title>Something went wrong</title>
    </head>
    <body>
        <div>Sorry, something went wrong while processing your request.</div>
        <c:if test="${not empty errorMessage}">
            <div>Details: ${errorMessage}</div>
        </c:if>
        <div><a href="/library">Back to library</a></div>
    </body>
</html>
