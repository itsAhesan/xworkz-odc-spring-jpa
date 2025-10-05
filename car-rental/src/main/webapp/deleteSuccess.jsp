
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>

 <a href="/car-rental/addCarForm">Add Cars</a>
  <a href="/car-rental/home">Back</a>
<h1 >List of Cars</h1>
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
            <td> <a href="/car-rental/view/${car.id}">view</a> </td>
            <td> <a href="/car-rental/editById/${car.id}">edit</a> </td>
            <td> <a href="/car-rental/delete/${car.id}">Delete</a> </td>
        </tr>
    </c:forEach>
</table>


</body>





</html>