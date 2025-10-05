
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
     <%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>

<h1>Welcome to Tourism</h1>
<a href="getAll">Get All TOURISM</a>
<a href="home">Back</a>
<form action="updateById" method="post">
    ID:<input type="number" name="id" value="${tourist.id}" readonly> <br><br>
    TouristName:<input type="text" name="touristName" value="${tourist.touristName}" required> <br><br>
    Destination:<input type="text" name="destination" value="${tourist.destination}" required> <br><br>
    Days:<input type="number" name="days" value="${tourist.days}" required> <br><br>
    Fee:<input type="number" name="fee" value="${tourist.fee}" required> <br><br>
    PersonCount:<input type="number" name="personCount" value="${tourist.personCount}" required> <br><br>
<input type="submit" value="submit">


</form>

</body>
</html>