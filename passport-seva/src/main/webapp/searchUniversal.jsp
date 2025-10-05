
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>


<h1 >All Passports</h1>

<a href="home">home</a> |
<a href="formOfPassport">Add Passports</a>

<br>
<form action="searchUniversal" method="get">
    <input type="text" name="keyword" placeholder="Search (Any field)" required>
    <input type="submit" value="Search">
</form>

<table border="1" cellpadding="8" cellspacing="0">
    <tr style="background-color: #f2f2f2;">
        <th>Passport Id</th>
        <th>Login Id</th>
        <th>Password</th>
        <th>Confirm Password</th>
        <th>Hint Question</th>
        <th>Hint Answer</th>
        <th>Passport Office</th>
        <th>Given Name</th>
        <th>Surname</th>

        <th>DOB</th>
        <th>Email</th>

        <th>Phone Number</th>
        <th>Login Same As Email</th>
        <th>View</th>
        <th>Edit</th>
        <th>Delete</th>

    </tr>
    <c:forEach var="passport" items="${passports}">
        <tr>
            <td>${passport.passportId}</td>
            <td>${passport.loginId}</td>
            <td>${passport.password}</td>
            <td>${passport.confirmPassword}</td>
            <td>${passport.hintQuestion}</td>
            <td>${passport.hintAnswer}</td>
            <td>${passport.passportOffice}</td>
            <td>${passport.givenName}</td>
            <td>${passport.surname}</td>
            <td>${passport.dob}</td>
            <td>${passport.emailId}</td>
            <td>${passport.phoneNumber}</td>
            <td>${passport.loginSameAsEmail}</td>
            <td> <a href="view/${passport.passportId}">view</a></td>
            <td> <a href="edit/${passport.passportId}">edit</a></td>
            <td> <a href="delete/${passport.passportId}">delete</a></td>

        </tr>
    </c:forEach>

       <c:if test="${empty Passports}">
                <tr>
                    <td colspan="8" style="text-align:center;">No records found</td>
                </tr>
            </c:if>


</table>


</body>





</html>