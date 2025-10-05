
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<body>
<a href="/passport-seva/home">home</a> |
<a href="/passport-seva/formOfPassport">Add Passports</a> |
<a href="/passport-seva/viewAllPassports">View All Passports</a>

<h2>View</h2>

${passport}
<br><br>
${passport.passportId} <br>
${passport.loginId} <br>
${passport.password} <br>
${passport.confirmPassword}<br>
${passport.hintQuestion}<br>
${passport.hintAnswer}<br>
${passport.passportOffice}<br>
${passport.givenName}<br>
${passport.surname}<br>
${passport.dob}<br>
${passport.emailId}<br>
${passport.phoneNumber}<br>
${passport.loginSameAsEmail}<br>




</body>

</html>