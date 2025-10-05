<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page isELIgnored="false" %>

<html>
<body>

 <h1>Add New Car</h1>

 <a href="/car-rental/home">Back</a>
<a href="/car-rental/viewCars">View Cars</a>

      <form action="/car-rental/update" method="post">

        ID:<input type="text"  name="id" value="${car.id}" readonly>
      	Brand:<input type="text"  name="brand" value="${car.brand}">
      	Model:<input type="text"  name="model" value="${car.model}">
	    Registration Number:<input type="text"  name="registrationNumber" value="${car.registrationNumber}">
	    Price Per Day:<input type="number" name="pricePerDay" value="${car.pricePerDay}">

	    <button type="submit">Update</button>

      </form>

</body>
</html>