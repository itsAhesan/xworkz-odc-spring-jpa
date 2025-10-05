
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>

 <a href="addCarForm">Add Cars</a>
  <a href="home">Back</a>
<h1 >List of Cars</h1>
<br>
<form action="searchUniversal" method="get">
    <input type="text" name="keyword" placeholder="Search (Any field)" required>
    <input type="submit" value="Search">
</form>

<br>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Brand</th>
        <th>Model</th>
        <th>Registration Number</th>
        <th>Price Per Day</th>
        <th>Actions</th>
        <th>Update</th>
        <th>Delete</th>

    </tr>
    <c:forEach var="car" items="${cars}">
        <tr>
            <td>${car.id}</td>
            <td>${car.brand}</td>
            <td>${car.model}</td>
            <td>${car.registrationNumber}</td>
            <td>${car.pricePerDay}</td>
            <td> <a href="view/${car.id}">view</a> </td>
            <td> <a href="editById/${car.id}">edit</a> </td>
            <td> <a href="delete/${car.id}">Delete</a> </td>
        </tr>
    </c:forEach>
</table>


</body>





</html>