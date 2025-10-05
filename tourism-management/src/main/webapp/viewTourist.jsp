<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Tourism List</title>
</head>
<body>

<a href="home">Back</a> |
<a href="redirectTtoForm">Redirect to form</a>

<h1>Tourism List</h1>

<!-- 🔍 Search Form -->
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


<!-- 📝 Table of Tourists -->
<table border="1" cellpadding="8" cellspacing="0">
    <tr style="background-color: #f2f2f2;">
        <th>ID</th>
        <th>Tourist Name</th>
        <th>Destination</th>
        <th>Days</th>
        <th>Fee</th>
        <th>Person Count</th>
        <th>Action</th>
        <th>Delete</th>
    </tr>


        <tr>
            <td>${tourist.id}</td>
            <td>${tourist.touristName}</td>
            <td>${tourist.destination}</td>
            <td>${tourist.days}</td>
            <td>${tourist.fee}</td>
            <td>${tourist.personCount}</td>
            <td>
                <a href="edit/${tourist.id}">Edit</a> /
                <a href="update?id=${tourist.id}">Update</a>
            </td>
            <td>
                <a href="delete/${tourist.id}" onclick="return confirm('Are you sure you want to delete this record?');">Delete</a>
            </td>
        </tr>


    <c:if test="${empty listOfTourism}">
        <tr>
            <td colspan="8" style="text-align:center;">No records found</td>
        </tr>
    </c:if>
</table>

</body>
</html>
