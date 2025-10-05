
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
     <%@ page isELIgnored="false" %>

<html>
<body>
<h2>Get By ID</h2>

${tourist}

  ${tourist.id}
             ${tourist.touristName}
             ${tourist.destination}
             ${tourist.days}
             ${tourist.fee}
             ${tourist.personCount}

<a href="/tourism-management/test">Test</a>

</body>
</html>
