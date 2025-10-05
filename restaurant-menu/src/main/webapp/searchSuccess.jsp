
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>


<h1 >Menu Items</h1>

<a href="home">home</a> |
<a href="addItemForm">Add Items</a> |
<a href="viewItems">View Items</a>


<form action="searchMenuItemsUniversal" method="get">
    <input type="text" name="keyword" placeholder="Search (ID, Dish Name, Category, Price, Description)" required>
    <input type="submit" value="Search">
</form>


<table border="1" cellpadding="8" cellspacing="0">
    <tr style="background-color: #f2f2f2;">

        <th>ID</th>
        <th>Dish Name</th>
        <th>Description</th>
        <th>Category</th>
        <th>Price</th>
        <th>Actions</th>
        <th>Update</th>
        <th>Delete</th>

    </tr>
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



      <c:if test="${empty menu}">
            <tr>
                <td colspan="8" style="text-align:center;">No records found</td>
            </tr>
        </c:if>

</table>


</body>





</html>