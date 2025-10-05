<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Profile Updated | My E-Commerce</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">


<div class="container mt-5">
    <div class="card shadow-lg p-4">
        <h2 class="text-success mb-3">✅ Profile Updated Successfully!</h2>


        <div class="d-flex align-items-center">
            <!-- Profile picture -->


            <c:if test="${not empty user.profilePic}">
                <img src="${profilePic}"
                     alt="Profile Picture"
                     class="rounded-circle me-3"
                     width="100" height="100">
            </c:if>

            <!-- User details -->
            <div>
                <h4 class="mb-1">${user.name}</h4>
                <p class="text-muted mb-0">${user.email}</p>
            </div>
        </div>

        <hr>


          <div class="d-flex gap-2">
                    <a href="viewProfile" class="btn btn-warning">✏️ View Details</a>
                     <a href="dashboard" class="btn btn-success">📊 Dashboard</a>
                    <a href="home" class="btn btn-primary">🏠 Back to Home</a>
                    <a href="logout" class="btn btn-danger">🚪 Logout</a>
                </div>



    </div>
</div>

</body>
</html>
