
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html  id="viewBooks" >
    <head>
        <title>View Books</title>
        <link href="<c:url value="/css/common.css"/>" rel="stylesheet" type="text/css">
    </head>
    <body>
        <table>
            <thead>
                <tr>
                    <th>ISBN</th>
                    <th>Name</th>
                    <th>Author</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${books}" var="book">
                    <tr>
                        <td><c:out value="${book.isbn}"/></td>
                        <td><c:out value="${book.bName}"/></td>
                        <td><c:out value="${book.author}"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>