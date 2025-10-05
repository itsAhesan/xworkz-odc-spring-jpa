<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>My Profile | My E-Commerce</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg p-4">
        <div class="d-flex align-items-center">
            <!-- Profile Picture -->
            <c:if test="${not empty user.profilePic}">
                <img src="${profilePic}"
                     alt="Profile Picture"
                     class="rounded-circle me-4 shadow"
                     width="120" height="120">
            </c:if>

            <!-- Basic Info -->
            <div>
                <h3 class="mb-1">${user.name}</h3>
                <p class="text-muted mb-0">${user.email}</p>
                <p class="text-muted mb-0">${user.phoneNumber}</p>
            </div>
        </div>

        <hr>

        <!-- More Details -->
        <div class="row">
            <div class="col-md-6">
                <p><strong>Date of Birth:</strong> ${user.dob}</p>
                <p><strong>Gender:</strong> ${user.gender}</p>
                <p><strong>State:</strong> ${user.state}</p>
            </div>
            <div class="col-md-6">
                <p><strong>City:</strong> ${user.city}</p>
                <p><strong>Pincode:</strong> ${user.pincode}</p>
                <p><strong>Address:</strong> ${user.address}</p>
            </div>
        </div>

        <hr>

        <!-- Actions -->
        <div class="d-flex gap-2">
            <a href="editProfile" class="btn btn-warning">✏️ Edit Profile</a>
             <a href="dashboard" class="btn btn-success">📊 Dashboard</a>
            <a href="home" class="btn btn-primary">🏠 Back to Home</a>
            <a href="logout" class="btn btn-danger">🚪 Logout</a>
        </div>
    </div>
</div>

</body>
</html>
