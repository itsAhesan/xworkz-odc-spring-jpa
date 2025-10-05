<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register | My E-Commerce</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Select2 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css" rel="stylesheet" />
    <link href="https://cdn.jsdelivr.net/npm/select2-bootstrap-5-theme@1.3.0/dist/select2-bootstrap-5-theme.min.css" rel="stylesheet" />
    <style>
        body {
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }
        footer {
            margin-top: auto;
            background: #343a40;
            color: #fff;
            text-align: center;
            padding: 15px 0;
        }
        .navbar-brand img {
            height: 40px;
        }
        .error-message {
            color: red;
            font-size: 0.9rem;
            display: none;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark px-3">
    <a class="navbar-brand d-flex align-items-center" href="#">
        <img src="https://getbootstrap.com/docs/5.3/assets/brand/bootstrap-logo-shadow.png" alt="Logo">
        <span class="ms-2">My E-Commerce</span>
    </a>
    <div class="ms-auto">
        <a href="register" class="btn btn-outline-light me-2">Register</a>
        <a href="login" class="btn btn-light">Login</a>
    </div>
</nav>

<!-- Messages -->
<div class="container mt-4">
    <c:if test="${not empty error}">
        <div class="alert alert-danger text-center">${error}</div>
    </c:if>
    <c:if test="${not empty message}">
        <div class="alert alert-success text-center">${message}</div>
    </c:if>
</div>

<!-- Registration Form -->
<div class="container mt-3">
    <h2 class="text-center mb-4">User Registration</h2>
    <form action="register" method="post" enctype="multipart/form-data" onsubmit="return validateForm()" class="mx-auto" style="max-width: 600px;">

        <!-- Name -->
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" name="name" id="name" class="form-control" required minlength="3">
            <div class="invalid-feedback">Name must be at least 3 characters.</div>
        </div>

        <!-- Email -->
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" id="email" class="form-control" required>
            <div class="invalid-feedback">Please enter a valid email.</div>
            <span id="emailError" style="color: red;"></span>
        </div>

        <!-- Phone Number -->
        <div class="mb-3">
            <label class="form-label">Phone Number</label>
            <input type="text" name="phoneNumber" id="phoneNumber" class="form-control" required pattern="^[0-9]{10}$">
            <div class="invalid-feedback">Phone number must be 10 digits.</div>
            <span id="phoneError" style="color: red;"></span>
        </div>

        <!-- DOB -->
        <div class="mb-3">
            <label class="form-label">Date of Birth</label>
            <input type="date" name="dob" id="dob" class="form-control" required>
        </div>

        <!-- Gender -->
        <div class="mb-3">
            <label class="form-label">Gender</label>
            <select name="gender" id="gender" class="form-select" required>
                <option value="">-- Select --</option>
                <option>Male</option>
                <option>Female</option>
                <option>Other</option>
            </select>
        </div>

        <!-- State -->
        <div class="mb-3">
            <label class="form-label">State</label>
            <select name="state" id="state" class="form-select select2" required>
                <option value="">-- Select State --</option>
            </select>
        </div>

        <!-- City -->
        <div class="mb-3">
            <label class="form-label">City</label>
            <select name="city" id="city" class="form-select select2" disabled required>
                <option value="">-- Select City --</option>
            </select>
        </div>

        <!-- Pincode -->
        <div class="mb-3">
            <label class="form-label">Pincode</label>
            <select name="pincode" id="pincode" class="form-select select2" disabled required>
                <option value="">-- Select Pincode --</option>
            </select>
        </div>

        <!-- Address -->
        <div class="mb-3">
            <label class="form-label">Address</label>
            <textarea name="address" id="address" class="form-control" rows="3" required minlength="10"></textarea>
            <div class="invalid-feedback">Address must be at least 10 characters.</div>
        </div>

        <!-- Password -->
        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" id="password" class="form-control" required minlength="6">
        </div>

        <!-- Confirm Password -->
        <div class="mb-3">
            <label class="form-label">Confirm Password</label>
            <input type="password" name="confirmPassword" id="confirmPassword" class="form-control" required minlength="6">
            <div class="error-message" id="passwordError">Passwords do not match.</div>
        </div>

        <!-- Profile Picture -->
        <div class="mb-3">
            <label class="form-label">Profile Picture</label>
            <input type="file" name="profilePic" id="profilePic" class="form-control" accept="image/*" required>
            <div class="invalid-feedback">Please upload a profile picture.</div>
        </div>

        <!-- Submit -->
        <div class="d-grid">
            <button type="submit" class="btn btn-primary">Register</button>
        </div>
    </form>
</div>
<br>

<!-- Footer -->
<footer>
    <p>&copy; 2025 My E-Commerce. All Rights Reserved.</p>
</footer>

<!-- jQuery -->
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<!-- Select2 JS -->
<script src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>
<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<!-- Custom Validation + API Integration -->
<script>

let isPhoneValid = true;
  let isEmailValid = true;

  const API_KEY = "U29YOTVBZVV0ZWpPZHFNUkpsaGF0SmJuQW9UdVpsVW9YcDRlZHk2Rg=="; // your CSC API key
  const CSC_BASE_URL = "https://api.countrystatecity.in/v1/countries/IN";

  $.ajaxSetup({
    headers: { "X-CSCAPI-KEY": API_KEY }
  });

  $(function () {
    const $state = $('#state');
    const $city = $('#city');
    const $pincode = $('#pincode');

    // (optional) Select2 init
    $('.select2').select2({ theme: 'bootstrap-5', width: '100%' });

    // Load states
    var statesUrl = CSC_BASE_URL + '/states';
    console.log('Fetching states from:', statesUrl);
    $.ajax({
      url: statesUrl,
      method: 'GET',
      dataType: 'json'
    }).done(function (states) {
      $state.html('<option value="">-- Select State --</option>');
      states.sort(function(a,b){ return a.name.localeCompare(b.name); });
      states.forEach(function (st) {
        $state.append('<option value="' + st.iso2 + '">' + st.name + '</option>');
      });
    }).fail(function (xhr, status, err) {
      console.error('Failed to load states:', status, err, xhr.responseText);
      alert('Could not load states. See console for details.');
    });

    // When state changes -> fetch cities
    $state.on('change', function () {
      var stateCode = this.value;
      $city.prop('disabled', true).html('<option value="">-- Select City --</option>');
      $pincode.prop('disabled', true).html('<option value="">-- Select Pincode --</option>');
      if (!stateCode) return;

      var citiesUrl = CSC_BASE_URL + '/states/' + encodeURIComponent(stateCode) + '/cities';
      console.log('Fetching cities from:', citiesUrl);
      $.ajax({
        url: citiesUrl,
        method: 'GET',
        dataType: 'json'
      }).done(function (cities) {
        $city.prop('disabled', false).html('<option value="">-- Select City --</option>');
        cities.sort(function(a,b){ return a.name.localeCompare(b.name); });
        cities.forEach(function (ct) {
          $city.append('<option value="' + ct.name + '">' + ct.name + '</option>');
        });
      }).fail(function (xhr, status, err) {
        console.error('Failed to load cities:', status, err, xhr.responseText);
      });
    });

    // When city changes -> fetch pincodes
   $city.on('change', function () {
       var cityName = this.value;
       $pincode.prop('disabled', true).html('<option value="">-- Select Pincode --</option>');
       if (!cityName) return;

       var pinUrl = 'http://localhost:8080/e-commerce/pincode/' + encodeURIComponent(cityName);
       console.log('Fetching pincodes from:', pinUrl);

       $.ajax({
           url: pinUrl,
           method: 'GET',
           dataType: 'json'
       }).done(function (data) {
           if (data && data[0] && data[0].Status === 'Success') {
               $pincode.prop('disabled', false);
               var seen = {};
               data[0].PostOffice.forEach(function (po) {
                   if (!seen[po.Pincode]) {
                       seen[po.Pincode] = true;
                       $pincode.append('<option value="' + po.Pincode + '">' + po.Pincode + '</option>');
                   }
               });
           } else {
               $pincode.prop('disabled', true);
           }
       }).fail(function (xhr, status, err) {
           console.error('Failed to load pincodes:', status, err, xhr.responseText);
       });
   });









        // When city changes -> fetch pincodes (via India Postal API)
        $city.on('change', function () {
            const cityName = $(this).val();
            $pincode.empty().append('<option value="">-- Select Pincode --</option>');

            if (cityName) {
                $.getJSON(`https://api.postalpincode.in/postoffice/${cityName}`, function (data) {
                    if (data[0].Status === "Success") {
                        $pincode.prop("disabled", false);
                        data[0].PostOffice.forEach(function (po) {
                            $pincode.append(`<option value="${po.Pincode}">${po.Pincode}</option>`);
                        });
                    } else {
                        $pincode.prop("disabled", true);
                    }
                });
            } else {
                $pincode.prop("disabled", true);
            }
        });

        // Attach validations
        document.getElementById("name").addEventListener("blur", validateName);
        document.getElementById("email").addEventListener("blur", function(){
            validateEmail();
            checkEmail();
        });
        document.getElementById("phoneNumber").addEventListener("blur", function(){
            validatePhone();
            checkPhoneNumber();
        });
        document.getElementById("address").addEventListener("blur", validateAddress);
        document.getElementById("confirmPassword").addEventListener("blur", validatePasswords);
        document.getElementById("password").addEventListener("blur", validatePasswords);
    });

    function validateName() {
        const name = document.getElementById("name");
        if (name.value.trim().length < 3) {
            name.classList.add("is-invalid");
            return false;
        } else {
            name.classList.remove("is-invalid");
            return true;
        }
    }

    function validateEmail() {
        const email = document.getElementById("email");
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    //    const emailRegex = /^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$/;
        if (email.value.trim() === "" || !emailRegex.test(email.value.trim())) {
            email.classList.add("is-invalid");
            return false;
        } else {
            email.classList.remove("is-invalid");
            return true;
        }
    }

    function validatePhone() {
        const phone = document.getElementById("phoneNumber");
        const phoneRegex = /^[0-9]{10}$/;
        if (!phoneRegex.test(phone.value.trim())) {
            phone.classList.add("is-invalid");
            return false;
        } else {
            phone.classList.remove("is-invalid");
            return true;
        }
    }

    function validateAddress() {
        const address = document.getElementById("address");
        if (address.value.trim().length < 10) {
            address.classList.add("is-invalid");
            return false;
        } else {
            address.classList.remove("is-invalid");
            return true;
        }
    }



    function validatePasswords() {
        const password = document.getElementById("password");
        const confirmPassword = document.getElementById("confirmPassword");
        const errorMsg = document.getElementById("passwordError");



        if (password.value !== confirmPassword.value || password.value.length < 6) {
            confirmPassword.classList.add("is-invalid");
            errorMsg.style.display = "block";
            return false;
        } else {
            confirmPassword.classList.remove("is-invalid");
            errorMsg.style.display = "none";
            return true;
        }
    }

    function validateForm() {
        let valid = true;
        if (!validateName()) valid = false;
        if (!validateEmail() || !isEmailValid) valid = false;
        if (!validatePhone() || !isPhoneValid) valid = false;
        if (!validateAddress()) valid = false;
        if (!validatePasswords()) valid = false;
        return valid;
    }

    // AJAX check email
    function checkEmail() {
        const email = document.getElementById('email').value;
        if (email !== "") {
            var xhttp = new XMLHttpRequest();
            xhttp.open("GET", "http://localhost:8080/e-commerce/checkEmail?email=" + email);
            xhttp.send();
            xhttp.onload = function () {
                document.getElementById("emailError").innerHTML = this.responseText;
                isEmailValid = !this.responseText.includes("Email already exists!");
            }
        }
    }

    // AJAX check phone number
    function checkPhoneNumber() {
        const phone = document.getElementById('phoneNumber').value;
        if (phone !== "") {
            var xhttp = new XMLHttpRequest();
            xhttp.open("GET", "http://localhost:8080/e-commerce/checkPhoneNumber?phoneNumber=" + phone);
            xhttp.send();
            xhttp.onload = function () {
                document.getElementById("phoneError").innerHTML = this.responseText;
                isPhoneValid = !this.responseText.includes("Phone number already exists!");
            }
        }
    }
</script>

</body>
</html>
