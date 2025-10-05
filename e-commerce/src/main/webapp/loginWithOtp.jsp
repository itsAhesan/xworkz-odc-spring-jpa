<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login with OTP | My E-Commerce</title>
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

        .timer {
            color: blue;
            font-weight: bold;
            font-size: 22px;
        }

        .disabled-form {
            pointer-events: none;
            opacity: 0.6;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark px-3">
    <a class="navbar-brand d-flex align-items-center" href="/">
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
    <c:if test="${not empty message}">
        <div class="alert alert-success text-center">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger text-center">${error}</div>
    </c:if>
</div>

<!-- OTP Form -->
<div class="container mt-5">
    <h2 class="text-center mb-3">OTP Verification</h2>
    <p class="text-center text-muted">An OTP has been sent to your registered email. Please enter it below.</p>

    <!-- Countdown Timer -->
    <div class="text-center mb-3">
        <span class="timer" id="timer">02:00</span>
    </div>

    <form id="otpForm" action="verifyOtp" method="post" onsubmit="return validateOtpForm()"
          class="mx-auto" style="max-width: 400px;">

        <!-- OTP -->
        <div class="mb-3">
            <label class="form-label">Enter OTP</label>
            <input type="text" name="otp" id="otp" class="form-control" maxlength="6" required>
            <div class="invalid-feedback">Please enter a valid 6-digit OTP.</div>
        </div>

        <!-- Submit -->
        <div class="d-grid">
            <button type="submit" class="btn btn-primary">Verify OTP</button>
        </div>
    </form>

    <!-- Expired Message -->
    <div id="expiredMessage" class="alert alert-danger text-center mt-3 d-none">
        OTP expired! Please request a new one.
    </div>
    <!-- Resend OTP -->
    <div class="text-center mt-3">
        <button id="resendBtn" class="btn btn-link" type="button" disabled>Resend OTP (<span id="countdown">120</span>s)</button>
    </div>



</div>

<!-- Footer -->
<footer>
    <p>&copy; 2025 My E-Commerce. All Rights Reserved.</p>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<!-- Custom JS Validation & Timer -->
<script>
    // OTP validation
    function validateOtpForm() {
        const otp = document.getElementById("otp");
        const otpRegex = /^[0-9]{6}$/; // only 6-digit numbers
        if (!otpRegex.test(otp.value.trim())) {
            otp.classList.add("is-invalid");
            return false;
        } else {
            otp.classList.remove("is-invalid");
            return true;
        }
    }

    // Timer setup
    let timeLeft = 120;
    let cooldownLeft = 120; // 2 minutes cooldown
    let timerInterval;
    let cooldownInterval;
    const timerElement = document.getElementById("timer");
    const countdownElement = document.getElementById("countdown");
    const otpForm = document.getElementById("otpForm");
    const expiredMessage = document.getElementById("expiredMessage");
    const resendBtn = document.getElementById("resendBtn");

    function updateTimerDisplay() {
        // Update main timer
        let minutes = Math.floor(timeLeft / 60);
        let seconds = timeLeft % 60;
        if (seconds < 10) seconds = "0" + seconds;
        if (minutes < 10) minutes = "0" + minutes;
        timerElement.textContent = minutes + ":" + seconds;
        
        // Update cooldown timer
        countdownElement.textContent = cooldownLeft;
        
        // Enable/disable resend button based on cooldown
        if (cooldownLeft <= 0) {
            resendBtn.disabled = false;
            resendBtn.textContent = "Resend OTP";
            clearInterval(cooldownInterval);
        } else {
            resendBtn.disabled = true;
            resendBtn.textContent = `Resend OTP (${cooldownLeft}s)`;
        }
    }

    function startTimer() {
        // Clear any existing intervals
        clearInterval(timerInterval);
        clearInterval(cooldownInterval);
        
        // Reset timers
        timeLeft = 120; // 2 minutes for OTP validity
        cooldownLeft = 120; // 2 minutes cooldown for resend
        
        // Update UI
        updateTimerDisplay();
        otpForm.classList.remove("disabled-form");
        expiredMessage.classList.add("d-none");
        resendBtn.disabled = true;
        
        // Start OTP validity timer
        timerInterval = setInterval(() => {
            timeLeft--;
            if (timeLeft >= 0) {
                updateTimerDisplay();
            } else {
                clearInterval(timerInterval);
                timerElement.textContent = "00:00";
                otpForm.classList.add("disabled-form");
                expiredMessage.classList.remove("d-none");
            }
        }, 1000);
        
        // Start cooldown timer
        cooldownInterval = setInterval(() => {
            if (cooldownLeft > 0) {
                cooldownLeft--;
                updateTimerDisplay();
            } else {
                clearInterval(cooldownInterval);
                resendBtn.disabled = false;
                resendBtn.textContent = "Resend OTP";
            }
        }, 1000);
    }

    // Start timer initially
    startTimer();

    // Handle Resend OTP click
    resendBtn.addEventListener("click", function () {
        // Don't do anything if still in cooldown
        if (cooldownLeft > 0) return;
        
        // Disable button to prevent multiple clicks
        resendBtn.disabled = true;
        resendBtn.textContent = "Sending...";
        
        // Call backend via fetch (AJAX)
        fetch("resendOtp", { 
            method: "POST",
            headers: {
                'Accept': 'application/json, text/html',
                'X-Requested-With': 'XMLHttpRequest'
            }
        })
        .then(async response => {
            const contentType = response.headers.get("content-type");
            
            // If response is JSON, parse it
            if (contentType && contentType.includes('application/json')) {
                const data = await response.json();
                if (!response.ok) {
                    throw new Error(data.message || 'Failed to resend OTP');
                }
                return data;
            } 
            // If response is HTML, it means the OTP was sent successfully
            // but the response is not in JSON format
            return { status: "success", message: "OTP has been resent successfully!" };
        })
        .then(data => {
            // Reset timers and show success message
            startTimer();
            alert(data.message || "OTP resent successfully!");
        })
        .catch(error => {
            console.error("Error:", error);
            alert(error.message || "Failed to resend OTP. Please try again later.");
        })
        .finally(() => {
            // Re-enable the button after a short delay
            setTimeout(() => {
                if (cooldownLeft > 0) {
                    resendBtn.disabled = true;
                    resendBtn.textContent = `Resend OTP (${cooldownLeft}s)`;
                } else {
                    resendBtn.disabled = false;
                    resendBtn.textContent = "Resend OTP";
                }
            }, 1000);
        });
    });
</script>


</body>
</html>
