
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>


<h1 >Menu Items</h1>

<a href="home">home</a> |
<a href="addItemForm">Add Items</a>


<form action="searchMenuItemsUniversal" method="get">
    <input type="text" name="keyword" placeholder="Search (ID, Dish Name, Category, Price, Description)" required>
    <input type="submit" value="Search">
</form>


<table border="1">
    <tr>
        <th>ID</th>
        <th>Dish Name</th>
        <th>Description</th>
        <th>Category</th>
        <th>Price</th>
        <th>Actions</th>
        <th>Update</th>
        <th>Delete</th>

    </tr>
    <c:forEach var="menu" items="${menuItems}">
        <tr>
            <td>${menu.id}</td>
            <td>${menu.dishName}</td>
            <td>${menu.description}</td>
            <td>${menu.category}</td>
            <td>${menu.price}</td>
            <td> <a href="view/${menu.id}">view</a></td>
            <td> <a href="edit/${menu.id}">edit</a></td>
            <td> <a href="delete/${menu.id}">delete</a></td>

        </tr>
    </c:forEach>
</table>


</body>





</html>