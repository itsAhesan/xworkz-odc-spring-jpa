<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Profile | My E-Commerce</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f8f9fa;
        }
        .card {
            border-radius: 15px;
        }
        .error-message {
            color: red;
            font-size: 0.9rem;
            display: none;
        }
    </style>
</head>
<body>

<div class="container mt-5">
    <div class="card shadow-lg p-4">
        <h3 class="mb-4 text-center">Edit Profile</h3>

        <form:form method="post" modelAttribute="user" action="updateProfile" enctype="multipart/form-data">

            <!-- Name -->
            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <form:input path="name" id="name" class="form-control" required="true" minlength="3"/>
                <div class="invalid-feedback">Name must be at least 3 characters.</div>
            </div>

            <!-- Email -->
            <div class="mb-3">
                <label class="form-label">Email</label>
                <form:input path="email" class="form-control" readonly="true"/>
            </div>

            <!-- Phone -->
            <div class="mb-3">
                <label class="form-label">Phone Number</label>
                <form:input path="phoneNumber" id="phoneNumber" class="form-control" required="true" pattern="^[0-9]{10}$"/>
                <div class="invalid-feedback">Phone number must be 10 digits.</div>
            </div>

            <!-- DOB -->
            <div class="mb-3">
                <label class="form-label">DOB</label>
                <form:input path="dob" type="date" class="form-control" required="true"/>
            </div>

            <!-- Gender -->
            <div class="mb-3">
                <label class="form-label">Gender</label>
                <form:select path="gender" class="form-select" required="true">
                    <form:option value="">-- Select --</form:option>
                    <form:option value="Male">Male</form:option>
                    <form:option value="Female">Female</form:option>
                    <form:option value="Other">Other</form:option>
                </form:select>
            </div>

            <!-- State -->
            <div class="mb-3">
                <label class="form-label">State</label>
                <form:select path="state" id="state" class="form-select" required="true"
                             data-saved-state="${user.state}">
                    <option value="">-- Select State --</option>
                </form:select>
            </div>

            <!-- City -->
            <div class="mb-3">
                <label class="form-label">City</label>
                <form:select path="city" id="city" class="form-select" required="true"
                             data-saved-city="${user.city}">
                    <option value="">-- Select City --</option>
                </form:select>
            </div>

            <!-- Pincode -->
            <div class="mb-3">
                <label class="form-label">Pincode</label>
                <form:select path="pincode" id="pincode" class="form-select" required="true"
                             data-saved-pin="${user.pincode}">
                    <option value="">-- Select Pincode --</option>
                </form:select>
            </div>

            <!-- Address -->
            <div class="mb-3">
                <label class="form-label">Address</label>
                <form:textarea path="address" id="address" rows="3" class="form-control" required="true" minlength="10"/>
                <div class="invalid-feedback">Address must be at least 10 characters.</div>
            </div>

            <!-- Profile Picture -->
            <div class="mb-3">
                <label class="form-label">Profile Picture</label>
                <input type="file" name="profilePicFile" id="profilePic" class="form-control" accept="image/*">
            </div>

            <!-- Buttons -->
            <div class="d-flex justify-content-between">
                <a href="home" class="btn btn-secondary">Cancel</a>
                <button type="submit" class="btn btn-success">Save Changes</button>
            </div>
        </form:form>
    </div>
</div>

<!-- JS (Bootstrap + Validation + Location Data) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
  const locationData = {
    "Karnataka": { "Bangalore": ["560001", "560002"], "Mysore": ["570001"], "Mangalore": ["575001"] },
    "Maharashtra": { "Mumbai": ["400001"], "Pune": ["411001"], "Nagpur": ["440001"] },
    "Tamil Nadu": { "Chennai": ["600001"], "Coimbatore": ["641001"], "Madurai": ["625001"] },
    "Delhi": { "New Delhi": ["110001"], "Dwarka": ["110075"], "Rohini": ["110085"] }
  };

  document.addEventListener("DOMContentLoaded", function () {
    const stateDropdown   = document.getElementById("state");
    const cityDropdown    = document.getElementById("city");
    const pincodeDropdown = document.getElementById("pincode");

    const savedState   = stateDropdown.dataset.savedState   || "";
    const savedCity    = cityDropdown.dataset.savedCity     || "";
    const savedPincode = pincodeDropdown.dataset.savedPin   || "";

    // Populate States
    Object.keys(locationData).forEach(state => {
      stateDropdown.add(new Option(state, state));
    });

    // If saved state not in list → add it manually
    if (savedState && ![...stateDropdown.options].some(o => o.value === savedState)) {
      stateDropdown.add(new Option(savedState, savedState));
    }
    stateDropdown.value = savedState;

    // Populate cities based on state
    function loadCities(st) {
      cityDropdown.innerHTML = '<option value="">-- Select City --</option>';
      pincodeDropdown.innerHTML = '<option value="">-- Select Pincode --</option>';
      if (st && locationData[st]) {
        Object.keys(locationData[st]).forEach(city => {
          cityDropdown.add(new Option(city, city));
        });
      }
    }

    // Populate pincodes based on city
    function loadPincodes(st, ct) {
      pincodeDropdown.innerHTML = '<option value="">-- Select Pincode --</option>';
      if (st && ct && locationData[st] && locationData[st][ct]) {
        locationData[st][ct].forEach(pin => pincodeDropdown.add(new Option(pin, pin)));
      }
    }

    // Handle state change
    stateDropdown.addEventListener("change", function () {
      loadCities(this.value);
    });

    // Handle city change
    cityDropdown.addEventListener("change", function () {
      loadPincodes(stateDropdown.value, this.value);
    });

    // --- Preselect city ---
    loadCities(savedState);
    if (savedCity) {
      if (![...cityDropdown.options].some(o => o.value === savedCity)) {
        cityDropdown.add(new Option(savedCity, savedCity));
      }
      cityDropdown.value = savedCity;
    }

    // --- Preselect pincode ---
    loadPincodes(savedState, savedCity);
    if (savedPincode) {
      if (![...pincodeDropdown.options].some(o => o.value === savedPincode)) {
        pincodeDropdown.add(new Option(savedPincode, savedPincode));
      }
      pincodeDropdown.value = savedPincode;
    }

    // ---- Validations ----
    document.getElementById("name").addEventListener("blur", validateName);
    document.getElementById("phoneNumber").addEventListener("blur", validatePhone);
    document.getElementById("address").addEventListener("blur", validateAddress);
  });

  function validateName() {
    const name = document.getElementById("name");
    const ok = name.value.trim().length >= 3;
    name.classList.toggle("is-invalid", !ok);
    return ok;
  }

  function validatePhone() {
    const phone = document.getElementById("phoneNumber");
    const ok = /^[0-9]{10}$/.test(phone.value.trim());
    phone.classList.toggle("is-invalid", !ok);
    return ok;
  }

  function validateAddress() {
    const address = document.getElementById("address");
    const ok = address.value.trim().length >= 10;
    address.classList.toggle("is-invalid", !ok);
    return ok;
  }
</script>

</body>
</html>
