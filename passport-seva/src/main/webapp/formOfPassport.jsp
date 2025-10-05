<html>
<body>
<a href="home">home</a> |
<a href="viewAllPassports">View All Passports</a>

<h2>Registration Form</h2>


      <form action="register" method="post">
      	Passport Office:<input type="text"  name="passportOffice"> <br><br>
      	Given name:<input type="text"  name="givenName"> <br><br>
	    Surname:<input type="text"  name="surname"> <br><br>
	    Date Of Birth:<input type="date" name="dob"> <br><br>

	    <span id="emailError" style="color: red;"></span>   <br>
	    E-mail Id:<input type="text"  name="emailId" id="email" onblur="loginemail()"> <br><br>

	     <span id="phoneError" style="color: red;"></span>  <br>
	     Phone Number:<input type="text"  name="phoneNumber" id="phone" onblur="loginPhone()"> <br><br>

	     <label>Do you want Login Id same as Email?*</label>


<input type="radio" name="loginSameAsEmail" value="Yes" > Yes
<input type="radio" name="loginSameAsEmail" value="No" checked> No <br><br>





        <span id="loginIdError" style="color: red;"></span>  <br>
	    Login Id:<input type="text"  name="loginId" id="loginId" onblur="lloginId()">  <br><br>


	    Password:<input type="text"  name="password"> <br><br>
	    Confirm Password:<input type="text"  name="confirmPassword"> <br><br>

	   <label>Hint Question*</label>
           <select name="hintQuestion" required>
               <option value="">--Select--</option>
               <option value="petName">What is your pet’s name?</option>
               <option value="birthCity">In which city were you born?</option>
               <option value="schoolName">What is your first school name?</option>
           </select><br><br>

            Hint Answer<input type="text" name="hintAnswer" required><br><br>



	    <button type="submit">Done</button>

      </form>


<script>

function loginemail() {
   const email=document.getElementById('email').value;
   console.log(email);
   if(email !== ""){
        var xhttp = new XMLHttpRequest();
        xhttp.open("GET", "http://localhost:8080/passport-seva/checkEmail?email=" + email);
        xhttp.send();


        xhttp.onload=function(){
        document.getElementById("emailError").innerHTML=this.responseText;
        }
   }
}

function loginPhone() {
   const phone=document.getElementById('phone').value;
   console.log(phone);
   if(phone !== ""){
        var xhttp = new XMLHttpRequest();
        xhttp.open("GET", "http://localhost:8080/passport-seva/checkPhone?phone=" + phone);
        xhttp.send();


        xhttp.onload=function(){
        document.getElementById("phoneError").innerHTML=this.responseText;
        }
   }
}



function lloginId() {
   const loginId=document.getElementById('loginId').value;
   console.log(loginId);
   if(loginId !== ""){
        var xhttp = new XMLHttpRequest();
        xhttp.open("GET", "http://localhost:8080/passport-seva/checkLoginId?loginId=" + loginId);
        xhttp.send();


        xhttp.onload=function(){
        document.getElementById("loginIdError").innerHTML=this.responseText;
        }
   }
}

</script>


</body>
</html>
