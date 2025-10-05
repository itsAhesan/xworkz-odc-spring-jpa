<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login Success | My E-Commerce</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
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
        .profile-pic {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #fff;
            cursor: pointer;
        }
        .profile-pic-large {
            width: 200px;
            height: 200px;
            border-radius: 50%;
            object-fit: cover;
            border: 4px solid #343a40;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark px-3">
    <a class="navbar-brand d-flex align-items-center" href="${pageContext.request.contextPath}/home">
        <img src="https://getbootstrap.com/docs/5.3/assets/brand/bootstrap-logo-shadow.png" alt="Logo">
        <span class="ms-2">My E-Commerce</span>
    </a>
    <div class="ms-auto d-flex align-items-center">
        <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-light me-2">Home</a>

        <!-- Profile Picture triggers Modal -->
        <div class="d-flex align-items-center text-white me-3">
            <img src="${profilePic}" alt="Profile Picture" class="profile-pic me-2"
                 data-bs-toggle="modal" data-bs-target="#profileModal">
            <span>Welcome, <strong>${name}</strong></span>
        </div>

        <a href="logout" class="btn btn-danger">Logout</a>
    </div>
</nav>

<!-- Success Message -->
<div class="container mt-5 text-center">
    <h2 class="mb-3">🎉 Login Successful!</h2>
    <p>Welcome back, <strong>${name}</strong>. You are now logged in.</p>

    <!-- Optional Large Profile Picture -->
    <div class="mt-4">

        <img src="${profilePic}" alt="Profile Picture Large" class="profile-pic-large"
             data-bs-toggle="modal" data-bs-target="#profileModal">
    </div>
</div>

<!-- Profile Modal -->
<div class="modal fade" id="profileModal" tabindex="-1" aria-labelledby="profileModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header bg-dark text-white">
        <h5 class="modal-title" id="profileModalLabel">User Profile</h5>
        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
      </div>


     <div class="modal-body text-center">
               <img src="${profilePic}" alt="Profile Picture" class="profile-pic-large mb-3">
               <h5 class="mb-3">${name}</h5>

               <table class="table table-bordered text-start">
                   <tr><th>Email</th><td>${user.email}</td></tr>
                   <tr><th>Phone</th><td>${user.phoneNumber}</td></tr>
                   <tr><th>DOB</th><td>${user.dob}</td></tr>
                   <tr><th>Gender</th><td>${user.gender}</td></tr>
                   <tr><th>Address</th><td>${user.address}</td></tr>
                   <tr><th>State</th><td>${user.state}</td></tr>
                   <tr><th>City</th><td>${user.city}</td></tr>
                   <tr><th>Pincode</th><td>${user.pincode}</td></tr>
               </table>
           </div>






      <div class="modal-footer">
        <a href="editProfile" class="btn btn-primary">Edit Profile</a>
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
      </div>
    </div>
  </div>
</div>

<!-- Footer -->
<footer>
    <p>&copy; 2025 My E-Commerce. All Rights Reserved.</p>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
