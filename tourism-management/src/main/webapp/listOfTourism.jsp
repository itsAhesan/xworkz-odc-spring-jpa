
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
     <%@ page isELIgnored="false" %>

<html>
<body>

<a href="home">Back</a> |
<a href="redirectTtoForm">Redirect to form</a>

<h1>Tourism List</h1>


<form action="searchTouristByName" method="get">
    <input type="text" name="keyword" placeholder="Search by Tourist Name" required>
    <input type="submit" value="Search">
</form>
<br>

<!-- 🔍 Universal Search Form -->
<form action="searchTouristUniversal" method="get">
    <input type="text" name="keyword" placeholder="Search (Name, Destination, Days, Fee, Person Count)" required>
    <input type="submit" value="Search">
</form>



<table border="1">
    <tr>
        <th>ID</th>
        <th>Tourist Name</th>
        <th>Destination</th>
        <th>Days</th>
        <th>Fee</th>
        <th>Person Count</th>
        <th>Action</th>
        <th>Delete</th>

    </tr>
    <c:forEach var="tourist" items="${listOfTourism}">
        <tr>
            <td>${tourist.id}</td>
            <td>${tourist.touristName}</td>
            <td>${tourist.destination}</td>
            <td>${tourist.days}</td>
            <td>${tourist.fee}</td>
            <td>${tourist.personCount}</td>
             <td>  <a href="edit/${tourist.getId() }">Edit / <a href="update?id=${tourist.getId() }">Update</a> </td>
                <td> <a href="delete/${tourist.getId() }">Delete</a> </td>
        </tr>
    </c:forEach>
</table>


</body>





</html>