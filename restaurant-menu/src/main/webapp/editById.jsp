
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>

<a href="/restaurant-menu/home">Home</a> |
<a href="/restaurant-menu/viewItems">View Items</a>

 <h1>Edit Items</h1>
      <form action="/restaurant-menu/update" method="post">

        ID:<input type="text" name="id" value="${edit.id}" readonly>
      	Dish Name:<input type="text"  name="dishName" value="${edit.dishName}">
      	Description:<input type="text"  name="description" value="${edit.description}">
	    Category:<input type="text"  name="category" value="${edit.category}">
	    Price:<input type="number" name="price" value="${edit.price}">

	    <button type="submit">Done</button>

      </form>

</body>
</html>