
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>


<h1 >Menu Items</h1>

<a href="/restaurant-menu/home">home</a> |
<a href="/restaurant-menu/addItemForm">Add Items</a>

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
            <td> <a href="/restaurant-menu/view/${menu.id}">view</a></td>
            <td> <a href="/restaurant-menu/edit/${menu.id}">edit</a></td>
            <td> <a href="/restaurant-menu/delete/${menu.id}">delete</a></td>

        </tr>
    </c:forEach>
</table>


</body>





</html>