
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>


<h1 >All Passports</h1>

<a href="/passport-seva/home">home</a> |
<a href="/passport-seva/formOfPassport">Add Passports</a>

<table border="1">
    <tr>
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
            <td> <a href="/passport-seva/view/${passport.passportId}">view</a></td>
            <td> <a href="/passport-seva/edit/${passport.passportId}">edit</a></td>
            <td> <a href="/passport-seva/delete/${passport.passportId}">delete</a></td>

        </tr>
    </c:forEach>
</table>


</body>





</html>