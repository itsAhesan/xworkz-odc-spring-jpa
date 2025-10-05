
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<body>
<a href="/passport-seva/home">home</a> |
<a href="/passport-seva/viewAllPassports">View All Passports</a>

<h2>Edit Form</h2>


      <form action="/passport-seva/update" method="post">
        Passport Id:<input type="text"  name="passportId" value="${passport.passportId}" readOnly> <br><br>
      	Passport Office:<input type="text"  name="passportOffice" value="${passport.passportOffice}"> <br><br>
      	Given name:<input type="text"  name="givenName" value="${passport.givenName}"> <br><br>
	    Surname:<input type="text"  name="surname" value="${passport.surname}"> <br><br>
	    Date Of Birth:<input type="date" name="dob" value="${passport.dob}"> <br><br>

	    <span id="emailError" style="color: red;"></span>   <br>
	    E-mail Id:<input type="text"  name="emailId" id="email" value="${passport.emailId}" > <br><br>

	     <span id="phoneError" style="color: red;"></span>  <br>
	     Phone Number:<input type="text"  name="phoneNumber" id="phone" value="${passport.phoneNumber}" > <br><br>

	     <label>Do you want Login Id same as Email?*</label>


<input type="radio" name="loginSameAsEmail" value="Yes" value="${passport.loginSameAsEmail}" > Yes
<input type="radio" name="loginSameAsEmail" value="No" value="${passport.loginSameAsEmail}" checked> No <br><br>





        <span id="loginIdError" style="color: red;"></span>  <br>
	    Login Id:<input type="text"  name="loginId" id="loginId" value="${passport.loginId}" >  <br><br>


	    Password:<input type="text"  name="password" value="${passport.password}"> <br><br>
	    Confirm Password:<input type="text"  name="confirmPassword" value="${passport.confirmPassword}"> <br><br>

	   <label>Hint Question*</label>
           <select name="hintQuestion" required>
              <option value="">--Select--</option>
              <option value="petName" <c:if test="${passport.hintQuestion == 'petName'}">selected</c:if>>What is your pet’s name?</option>
              <option value="birthCity" <c:if test="${passport.hintQuestion == 'birthCity'}">selected</c:if>>In which city were you born?</option>
              <option value="schoolName" <c:if test="${passport.hintQuestion == 'schoolName'}">selected</c:if>>What is your first school name?</option>
           </select>
        <br><br>

            Hint Answer<input type="text" name="hintAnswer" value="${passport.hintAnswer}" required><br><br>



	    <button type="submit">update</button>

      </form>



</body>
</html>
