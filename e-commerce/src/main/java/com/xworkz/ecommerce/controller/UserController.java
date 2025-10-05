package com.xworkz.ecommerce.controller;

import com.xworkz.ecommerce.dto.UserDTO;
import com.xworkz.ecommerce.entity.OTPEntity;
import com.xworkz.ecommerce.entity.UserEntity;
import com.xworkz.ecommerce.service.UserService;
import com.xworkz.ecommerce.util.OtpUtil;
import com.xworkz.ecommerce.util.SecurityConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Controller
@RequestMapping("/")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("home")
    public String home() {
        System.out.println("home Page is working..");
        return "index";
    }

    @GetMapping("register")
    public String showRegistrationPage() {
        System.out.println("showRegistrationPage working");
        return "registration";
    }

    /*   @PostMapping("register")
       public String processRegistration(
               @Valid @ModelAttribute("user") UserDTO userDTO,
               BindingResult result,
               @RequestParam("profilePic") MultipartFile file,
               Model model) {

           System.out.println("processRegistration working");
           System.out.println(userDTO);
         System.out.println("pic == "+file);

           // 1. Validation errors
         *//*  if (result.hasErrors()) {
            System.out.println("Hello");
            return "registration";

        }*//*
     *//* if (result.hasErrors()) {
            System.out.println("Validation errors:");
            result.getAllErrors().forEach(error -> {
                System.out.println(error);
            });
            return "registration";
        }*//*


        try {
            // 2. Handle Profile Picture Upload
            if (!file.isEmpty()) {
              //  String uploadDir = "uploads/";
             //   String uploadDir = "src/main/webapp/uploads/";
                String uploadDir = System.getProperty("user.dir") + "/src/main/webapp/uploads/";

                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // unique file name
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path path = Paths.get(uploadDir + fileName);
                Files.write(path, file.getBytes());
                System.out.println("File saved to: " + path.toAbsolutePath());

                // save file name in DTO
                userDTO.setProfilePic(fileName);
            } else {
                userDTO.setProfilePic("default.png"); // fallback
            }

            // 3. Save user
            boolean isSaved = userService.saveUser(userDTO);

            if (isSaved) {
                // ✅ Generate random OTP
                String otp = OtpUtil.generateOtp(6);

                // save OTP
                userService.saveOtp(userDTO.getEmail(), otp);

                // send OTP via mail
                userService.mailSend(userDTO.getEmail(), otp);
                System.out.println("Otp sent for :" + userDTO.getEmail() + " : " + otp);

                return "loginWithOtp"; // go to OTP login page
            } else {
                // Email already exists
                model.addAttribute("error", "Email already exists! Please use another one.");
                return "registration";
            }

        } catch (Exception e) {
            model.addAttribute("error", "Failed to process registration: " + e.getMessage());
            return "registration";
        }
    }
*/

    @PostMapping("register")
    public String processRegistration(
            @Valid @ModelAttribute("user") UserDTO userDTO,
            BindingResult result,
            @RequestParam("profilePic") MultipartFile file,
            Model model,HttpSession session) {

        try {
            // 1. Handle Profile Picture Upload
            if (!file.isEmpty()) {
                // same path as ResourceHandler
                String uploadDir = "C:/Users/azareza/.SmartTomcat/e-commerce/e-commerce/uploads/";

                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // unique file name
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path path = Paths.get(uploadDir + fileName);
                Files.write(path, file.getBytes());
                System.out.println("File saved to: " + path.toAbsolutePath());

                // save file name in DTO
                userDTO.setProfilePic(fileName);
            } else {
                userDTO.setProfilePic("default.png"); // fallback
            }

            // 2. Save user
            boolean isSaved = userService.saveUser(userDTO);

            if (isSaved) {
                // ✅ Generate random OTP
                String otp = OtpUtil.generateOtp(6);

                // save OTP
                userService.saveOtp(userDTO.getEmail(), otp);

                // send OTP via mail
                userService.mailSend(userDTO.getEmail(), otp);
                System.out.println("Otp sent for :" + userDTO.getEmail() + " : " + otp);
                //  model.addAttribute("name"+ userDTO.getEmail());

                session.setAttribute("pendingUser", userDTO.getEmail());
                return "loginWithOtp"; // go to OTP login page
            } else {
                model.addAttribute("error", "Email already exists! Please use another one.");
                return "registration";
            }

        } catch (Exception e) {
            model.addAttribute("error", "Failed to process registration: " + e.getMessage());
            return "registration";
        }
    }



/*  @PostMapping("register")
  public String processRegistration(
      @Valid @ModelAttribute("user") UserDTO userDTO, BindingResult result, Model model) {

    System.out.println("processRegistration working");
    System.out.println(userDTO);

    if (result.hasErrors()) {
      return "registration";
    }

    boolean isSaved = userService.saveUser(userDTO);

    if (isSaved) { // ========== for mail send =======

      // emailSender.mailSend(email, otp);
      // ✅ Generate random OTP
      String otp = OtpUtil.generateOtp(6);

      userService.saveOtp(userDTO.getEmail(), otp); // save========

      // ✅ Send OTP via mail
      userService.mailSend(userDTO.getEmail(), otp);
      System.out.println("Otp sent for :" + userDTO.getEmail() + " : " + otp);

      return "loginWithOtp";
    }

    if (!isSaved) {
      // Email already exists
      model.addAttribute("error", "Email already exists! Please use another one.");
      return "registration"; // stay on registration page
    }

    // Success
    model.addAttribute("message", "Registration successful! Please login.");
    return "login";
  }*/

    @GetMapping("login")
    public String showLoginPage(Model model) {
        model.addAttribute("loginUser", new UserDTO());
        return "login";
    }

    @PostMapping("login")
    public String processLogin(@ModelAttribute("user") UserDTO userDTO,
                               Model model,
                               HttpSession session) {
        UserEntity user = userService.findByEmail(userDTO.getEmail());

        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "login";
        }

        if (userService.isAccountLocked(user)) {
            model.addAttribute(
                    "error",
                    "Account locked. Try again after "
                            + SecurityConstants.LOCK_DURATION_MINUTES
                            + " minutes.");
            return "login";
        }

        boolean isValid = userService.validateUser(userDTO);

        // fetch fresh user state after validation
        user = userService.findByEmail(userDTO.getEmail());

        if (isValid) {

            OTPEntity otpEntity = userService.checkOtpVerified(userDTO.getEmail());

            if (!otpEntity.isOtpVerified()) {          //Otp check
                // ✅ Generate random OTP
                String otp = OtpUtil.generateOtp(6);

                // update OTP

                otpEntity.setOtp(otp);
                userService.updateOtp(otpEntity);

                // send OTP via mail
                userService.mailSend(userDTO.getEmail(), otp);
                System.out.println("Otp sent for :" + userDTO.getEmail() + " : " + otp);
                //  model.addAttribute("name"+ userDTO.getEmail());

                // session.setAttribute("pendingUser", userDTO.getEmail());
                return "loginWithOtp";

            }

            UserDTO dto = userService.getUserByEmail(user.getEmail());


            // ✅ Build the web-accessible path for JSP
            String webPath = "/e-commerce/uploads/" + dto.getProfilePic();
            System.out.println("Web path : " + webPath);

            // Store in session + model

            session.setAttribute("loggedInUser", dto);

            model.addAttribute("user", dto);
            model.addAttribute("name", dto.getName());
            model.addAttribute("profilePic", webPath);  // ✅ only webPath is needed
            model.addAttribute("message", "Login Successful!");

            return "loginSuccess";
        } else {
            int attemptsLeft = SecurityConstants.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();

            if (userService.isAccountLocked(user)) {
                model.addAttribute(
                        "error",
                        "Account locked. Try again after "
                                + SecurityConstants.LOCK_DURATION_MINUTES
                                + " minutes.");
            } else {
                model.addAttribute("error", "Invalid email or password! Attempts left: " + attemptsLeft);
            }
            return "login";
        }
    }







  /*  @PostMapping("login")     //new login
    public String processLogin(@ModelAttribute("user") UserDTO userDTO,
                               Model model,
                               HttpSession session) {
        UserEntity user = userService.findByEmail(userDTO.getEmail());

        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "login";
        }

        if (userService.isAccountLocked(user)) {
            model.addAttribute(
                    "error",
                    "Account locked. Try again after "
                            + SecurityConstants.LOCK_DURATION_MINUTES
                            + " minutes.");
            return "login";
        }

        boolean isValid = userService.validateUser(userDTO);

        // fetch fresh user state after validation
        user = userService.findByEmail(userDTO.getEmail());

        if (isValid) {

           OTPEntity otpEntity = userService.checkOtpVerified(userDTO.getEmail());

            if (!otpEntity.isOtpVerified()) {          //Otp check
                // ✅ Generate random OTP
                String otp = OtpUtil.generateOtp(6);

                // update OTP

                otpEntity.setOtp(otp);
               userService.updateOtp(otpEntity);

                // send OTP via mail
                userService.mailSend(userDTO.getEmail(), otp);
                System.out.println("Otp sent for :" + userDTO.getEmail() + " : " + otp);
                //  model.addAttribute("name"+ userDTO.getEmail());

               // session.setAttribute("pendingUser", userDTO.getEmail());
                return "loginWithOtp";

            }
          *//*  if (!user.isOtpVerified()) {
                session.setAttribute("pendingUser", user.getEmail());
                model.addAttribute("error", "Please verify OTP before login.");
                return "otpVerification";
            }*//*






            UserDTO dto = userService.getUserByEmail(user.getEmail());

            // ✅ Build the web-accessible path for JSP
            String webPath = "/e-commerce/uploads/" + dto.getProfilePic();
            System.out.println("Web path : " + webPath);

            // Store in session + model

            session.setAttribute("loggedInUser", dto);

            model.addAttribute("user", dto);
            model.addAttribute("name", dto.getName());
            model.addAttribute("profilePic", webPath);  // ✅ only webPath is needed
            model.addAttribute("message", "Login Successful!");

            return "loginSuccess";
        } else {
            int attemptsLeft = SecurityConstants.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();

            if (userService.isAccountLocked(user)) {
                model.addAttribute(
                        "error",
                        "Account locked. Try again after "
                                + SecurityConstants.LOCK_DURATION_MINUTES
                                + " minutes.");
            } else {
                model.addAttribute("error", "Invalid email or password! Attempts left: " + attemptsLeft);
            }
            return "login";
        }
    }
*/

/*
    @PostMapping("login")
    public String processLogin(@ModelAttribute("user") UserDTO userDTO, Model model, HttpSession session) {
        UserEntity user = userService.findByEmail(userDTO.getEmail());

        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "login";
        }

        if (userService.isAccountLocked(user)) {
            model.addAttribute(
                    "error",
                    "Account locked. Try again after "
                            + SecurityConstants.LOCK_DURATION_MINUTES
                            + " minutes.");
            return "login";
        }

        boolean isValid = userService.validateUser(userDTO);

        // fetch fresh user state after validation
        user = userService.findByEmail(userDTO.getEmail());

        if (isValid) {
            UserDTO dto = userService.getUserByEmail(user.getEmail());

            System.out.println("dto == "+dto);

            // ✅ Build absolute file system path for debug
            String fileSystemPath = System.getProperty("user.dir") + "/uploads/" + dto.getProfilePic();
            System.out.println("Profile picture file system path: " + fileSystemPath);

            // ✅ Also build the web-accessible path (what browser should use)
            String webPath = "/uploads/" + dto.getProfilePic();
            System.out.println("Profile picture web path: " + webPath);

            // Store in session + model
            session.setAttribute("loggedInUser", dto);

            model.addAttribute("name", dto.getName());
            model.addAttribute("profilePic", webPath);
            model.addAttribute("fileSystemPath", fileSystemPath); // for debug on JSP
            model.addAttribute("message", "Login Successful!");

            return "loginSuccess";
        }
        else {
            int attemptsLeft = SecurityConstants.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();

            if (userService.isAccountLocked(user)) {
                model.addAttribute(
                        "error",
                        "Account locked. Try again after "
                                + SecurityConstants.LOCK_DURATION_MINUTES
                                + " minutes.");
            } else {
                model.addAttribute("error", "Invalid email or password! Attempts left: " + attemptsLeft);
            }
            return "login";
        }
    }
*/



/*    @PostMapping("login")
    public String processLogin(@ModelAttribute("user") UserDTO userDTO, Model model) {
        UserEntity user = userService.findByEmail(userDTO.getEmail());

        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "login";
        }

        if (userService.isAccountLocked(user)) {
            model.addAttribute(
                    "error",
                    "Account locked. Try again after "
                            + SecurityConstants.LOCK_DURATION_MINUTES
                            + " minutes.");
            return "login";
        }

        boolean isValid = userService.validateUser(userDTO);

        // fetch fresh user state after validation
        user = userService.findByEmail(userDTO.getEmail());

        if (isValid) {
            UserDTO dto = userService.getUserByEmail(user.getEmail());
            model.addAttribute("name", dto.getName());
            model.addAttribute("message", "Login Successful!");
            return "loginSuccess";
        } else {
            int attemptsLeft = SecurityConstants.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();

            if (userService.isAccountLocked(user)) {
                model.addAttribute(
                        "error",
                        "Account locked. Try again after "
                                + SecurityConstants.LOCK_DURATION_MINUTES
                                + " minutes.");
            } else {
                model.addAttribute("error", "Invalid email or password! Attempts left: " + attemptsLeft);
            }
            return "login";
        }
    }*/

  /*   @PostMapping("login")
  public String processLogin(@ModelAttribute("user") UserDTO userDTO, Model model) {
      UserEntity user = userService.findByEmail(userDTO.getEmail());

      if (user == null) {
          model.addAttribute("error", "User not found!");
          return "login";
      }

      if (userService.isAccountLocked(user)) {
          model.addAttribute("error", "Account locked. Try again after " +
                  SecurityConstants.LOCK_DURATION_MINUTES + " minutes.");
          return "login";
      }

      boolean isValid = userService.validateUser(userDTO);

      if (isValid) {
          UserDTO dto = userService.getUserByEmail(userDTO.getEmail());
          model.addAttribute("name", dto.getName());
          model.addAttribute("message", "Login Successful!");
          return "loginSuccess";
      } else {
          System.out.println("Got failed attempts: " + user.getFailedAttempts());
          int attemptsLeft = SecurityConstants.MAX_FAILED_ATTEMPTS - user.getFailedAttempts();
          if (userService.isAccountLocked(user)) {
              model.addAttribute("error", "Account locked. Try again after " +
                      SecurityConstants.LOCK_DURATION_MINUTES + " minutes.");
          } else {
              model.addAttribute("error", "Invalid email or password! Attempts left: " + attemptsLeft);
          }
          return "login";
      }
  }*/

  /* @PostMapping("login")
  public String processLogin(@ModelAttribute("user") UserDTO userDTO, Model model) {
    boolean isValid = userService.validateUser(userDTO);

    if (isValid) {

      UserDTO dto = userService.getUserByEmail(userDTO.getEmail());

      model.addAttribute("name", dto.getName());

      model.addAttribute("message", "Login Successful!");

      return "loginSuccess";
    } else {
      model.addAttribute("error", "Invalid email or password!");
      return "login";
    }
  }*/

    @PostMapping("verifyOtp")
    public String verifyOtp(@RequestParam("otp") String otp, Model model,HttpSession session) {

      //  Object pendingUser = session.getAttribute("pendingUser");

        System.out.println("Otp 1 : "+otp);


        boolean isValid = userService.validateOtp(otp);
        if (isValid) {



          //  userService.updateOtpVerified();

            return "otpVerified";
        } else {
            model.addAttribute("error", "Invalid Otp");
            return "loginWithOtp";
        }
    }

    @GetMapping("editProfile")
    public String showEditProfileForm(HttpSession session, Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
        System.out.println("UserDTO : " + loggedInUser);
        if (loggedInUser == null) {
            return "redirect:/login"; // if not logged in
        }


        model.addAttribute("user", loggedInUser);
        return "editProfile";  // JSP page
    }


  /*  @PostMapping("updateProfile")
    public String updateProfile(@ModelAttribute("user") UserDTO userDTO,
                                @RequestParam("profilePicFile") MultipartFile profilePicFile,
                                HttpSession session,
                                Model model) {

        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        userDTO.setId(loggedInUser.getId());

        // ✅ Handle profile pic upload
        if (!profilePicFile.isEmpty()) {
            try {
                String uploadDir = "C:/e-commerce/uploads/"; // change path as needed
                String fileName = System.currentTimeMillis() + "_" + profilePicFile.getOriginalFilename();
                Path path = Paths.get(uploadDir, fileName);
                Files.copy(profilePicFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

                // save relative name to DB
                userDTO.setProfilePic(fileName);
            } catch (Exception e) {
                e.printStackTrace();
                model.addAttribute("error", "Profile picture upload failed!");
                return "editProfile";
            }
        } else {
            // keep old pic if none uploaded
            userDTO.setProfilePic(loggedInUser.getProfilePic());
        }

        // ✅ update DB
        userService.updateUser(userDTO);

        UserDTO updatedUser = userService.getUserByEmail(userDTO.getEmail());
        String webPath = "/e-commerce/uploads/" + updatedUser.getProfilePic();

        session.setAttribute("loggedInUser", updatedUser);
        model.addAttribute("user", updatedUser);
        model.addAttribute("name", updatedUser.getName());
        model.addAttribute("profilePic", webPath);
        model.addAttribute("message", "Profile updated successfully!");

        return "loginSuccess";
    }

*/

    @PostMapping("updateProfile")
    public String updateProfile(@ModelAttribute("user") UserDTO userDTO,
                                @RequestParam("profilePicFile") MultipartFile profilePic,
                                HttpSession session,
                                Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login";
        }

        userDTO.setId(loggedInUser.getId());

        String uploadDir = "C:/Users/azareza/.SmartTomcat/e-commerce/e-commerce/uploads/";

        if (!profilePic.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + profilePic.getOriginalFilename();
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                File dest = new File(uploadDir + fileName);
                profilePic.transferTo(dest);

                userDTO.setProfilePic(fileName); // ✅ save only filename
            } catch (IOException e) {
                e.printStackTrace();
                model.addAttribute("error", "Profile picture upload failed!");
            }
        } else {
            userDTO.setProfilePic(loggedInUser.getProfilePic()); // keep old filename
        }

        // ✅ update DB
        userService.updateUser(userDTO);

        // ✅ fetch fresh from DB
        UserDTO updatedUser = userService.getUserByEmail(userDTO.getEmail());

        // ✅ session should still have clean user
        session.setAttribute("loggedInUser", updatedUser);

        // ✅ only in model, build web path
        System.out.println("Updated user : " + updatedUser);
        model.addAttribute("user", updatedUser);
        model.addAttribute("name", updatedUser.getName());
        model.addAttribute("profilePic", "/e-commerce/uploads/" + updatedUser.getProfilePic());
        model.addAttribute("message", "Profile updated successfully!");

        return "updateSuccess"; // or redirect:/viewProfile
    }


 /*   @PostMapping("updateProfile")
    public String updateProfile(@ModelAttribute("user") UserDTO userDTO,
                                @RequestParam("profilePicFile") MultipartFile profilePic, // changed name
                                HttpSession session,
                                Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        System.out.println("Logged in user : " + loggedInUser);
        System.out.println("UserDTO : " + userDTO);
        System.out.println("Profile pic : " + profilePic);


        if (loggedInUser == null) {
            return "redirect:/login";
        }

        userDTO.setId(loggedInUser.getId());

        // absolute path (matches your ResourceHandler)
        String uploadDir = "C:/Users/azareza/.SmartTomcat/e-commerce/e-commerce/uploads/";

        if (!profilePic.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + profilePic.getOriginalFilename();
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                File dest = new File(uploadDir + fileName);
                profilePic.transferTo(dest);

                userDTO.setProfilePic(fileName);
            } catch (IOException e) {
                e.printStackTrace();
                model.addAttribute("error", "Profile picture upload failed!");
            }
        } else {
            userDTO.setProfilePic(loggedInUser.getProfilePic());
        }

        userService.updateUser(userDTO);

        UserDTO updatedUser = userService.getUserByEmail(userDTO.getEmail());
        String webPath = "/uploads/" + updatedUser.getProfilePic();

        updatedUser.setProfilePic(webPath);

        session.setAttribute("loggedInUser", updatedUser);
        model.addAttribute("user", updatedUser);
        model.addAttribute("name", updatedUser.getName());
        model.addAttribute("profilePic", webPath);
        model.addAttribute("message", "Profile updated successfully!");

       return "updateSuccess";
     //   return "redirect:/loginSuccess";

    }

*/

/*
    @PostMapping("updateProfile")
    public String updateProfile(@ModelAttribute("user") UserDTO userDTO,
                                @RequestParam("profilePic") MultipartFile profilePic, // handle file
                                HttpSession session,
                                Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        System.out.println("Logged in user : " + loggedInUser);
        System.out.println("UserDTO : " + userDTO);
        System.out.println("Profile pic : " + profilePic);

        if (loggedInUser == null) {
            return "redirect:/login"; // session expired or not logged in
        }

        // keep same ID
        userDTO.setId(loggedInUser.getId());

        // ✅ Absolute upload directory (matches your ResourceHandler)
        String uploadDir = "C:/Users/azareza/.SmartTomcat/e-commerce/e-commerce/uploads/";

        // ✅ Handle profile picture upload
        if (!profilePic.isEmpty()) {
            try {
                // unique filename
                String fileName = UUID.randomUUID().toString() + "_" + profilePic.getOriginalFilename();

                // ensure directory exists
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                // save file
                File dest = new File(uploadDir + fileName);
                profilePic.transferTo(dest);

                // update DTO
                userDTO.setProfilePic(fileName);

            } catch (IOException e) {
                e.printStackTrace();
                model.addAttribute("error", "Profile picture upload failed!");
            }
        } else {
            // no new file → keep old one
            userDTO.setProfilePic(loggedInUser.getProfilePic());
        }

        // ✅ update in DB
        userService.updateUser(userDTO);

        // ✅ reload from DB
        UserDTO updatedUser = userService.getUserByEmail(userDTO.getEmail());

        // ✅ Web path (served by ResourceHandler)
        String webPath = "/uploads/" + updatedUser.getProfilePic();
        System.out.println("Web path : " + webPath);
        // ✅ update session + model
        session.setAttribute("loggedInUser", updatedUser);
        model.addAttribute("user", updatedUser);
        model.addAttribute("name", updatedUser.getName());
        model.addAttribute("profilePic", webPath);
        model.addAttribute("message", "Profile updated successfully!");

        return "loginSuccess";
    }
*/



    /* @PostMapping("updateProfile")        //Normal One
    public String updateProfile(@ModelAttribute("user") UserDTO userDTO,
                                HttpSession session,
                                Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // session expired or not logged in
        }


        userDTO.setId(loggedInUser.getId());


        userService.updateUser(userDTO);


        UserDTO updatedUser = userService.getUserByEmail(userDTO.getEmail());

        // ✅ Build proper path for profile picture again
        String webPath = "/e-commerce/uploads/" + updatedUser.getProfilePic();

        // Update session + model
        session.setAttribute("loggedInUser", updatedUser);
        model.addAttribute("user", updatedUser);
        model.addAttribute("name", updatedUser.getName());
        model.addAttribute("profilePic", webPath);
        model.addAttribute("message", "Profile updated successfully!");

        return "loginSuccess"; // redirect to success page
    }
*/

    @GetMapping("viewProfile")
    public String viewProfile(HttpSession session, Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // if session expired
        }

        // Make sure profile picture path is web-accessible
        String webPath = "/e-commerce/uploads/" + loggedInUser.getProfilePic();
        loggedInUser.setProfilePic(loggedInUser.getProfilePic()); // keep filename in session
        model.addAttribute("user", loggedInUser);
        model.addAttribute("profilePic", webPath);

        return "viewProfile";  // ✅ This maps to viewProfile.jsp
    }

    @GetMapping("dashboard")
    public String dashboard(HttpSession session, Model model) {
        // ✅ Check if user is already logged in
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            // If no session, redirect back to login
            return "redirect:/login";
        }

        // ✅ Reuse the same attributes as in processLogin
        String webPath = "/e-commerce/uploads/" + loggedInUser.getProfilePic();

        model.addAttribute("user", loggedInUser);
        model.addAttribute("name", loggedInUser.getName());
        model.addAttribute("profilePic", webPath);
        model.addAttribute("message", "Welcome back to your Dashboard!");

        return "loginSuccess";  // ✅ goes to your login success page
    }


/*
    @GetMapping("dashboard")
    public String dashboard(HttpSession session, Model model) {
        UserDTO loggedInUser = (UserDTO) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // if session expired
        }

        return "loginSuccess";  // ✅ This maps to dashboard.jsp
    }
*/


    @GetMapping("logout")
    public String logout(HttpSession session, Model model) {
        // Invalidate session to clear user data
        session.invalidate();

        // Optional: show logout success message
        model.addAttribute("message", "You have been logged out successfully!");

        // Redirect back to login page
        return "login";
    }

    @PostMapping("resendOtp")
    @ResponseBody
    public ResponseEntity<Map<String, String>> resendOtp(HttpSession session) {
        Map<String, String> response = new HashMap<>();
        String email = (String) session.getAttribute("pendingUser");
        
        if (email == null || email.isEmpty()) {
            response.put("status", "error");
            response.put("message", "Session expired. Please try again.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        try {
            // Generate new OTP
            String otp = OtpUtil.generateOtp(6);
            
            // Update OTP in database
            OTPEntity otpEntity = userService.checkOtpVerified(email);
            if (otpEntity == null) {
                // If no OTP record exists, create one
                userService.saveOtp(email, otp);
                // Get the newly created entity
                otpEntity = userService.checkOtpVerified(email);
            } 
            
            // Update existing OTP
            otpEntity.setOtp(otp);
            otpEntity.setOtpVerified(false);
            otpEntity.setOtpExpiryTime(LocalDateTime.now().plusMinutes(2));
            userService.updateOtp(otpEntity);
            
            // Send OTP via email
            try {
                userService.mailSend(email, otp);
                
                response.put("status", "success");
                response.put("message", "OTP has been resent successfully!");
                return ResponseEntity.ok(response);
            } catch (Exception e) {
                response.put("status", "error");
                response.put("message", "OTP generated but failed to send email. Please try again.");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.put("status", "error");
            response.put("message", "Failed to resend OTP. Please try again.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
