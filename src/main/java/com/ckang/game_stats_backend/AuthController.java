package com.ckang.game_stats_backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private EmailService emailService;

  private Map<String, String> otpStorage = new HashMap<>();

  @PostMapping("/login")
  public String login(@RequestBody User user) {
    User foundUser = userRepository.findByUsername(user.getUsername());
    if (foundUser != null && foundUser.getPassword().equals(user.getPassword())) {
      return "Login Success";
    }
    return "Login Failed";
  }

  @PostMapping("/register")
  public String register(@RequestBody User user) {

    if (user.getPassword() == null || user.getPassword().length() < 8) {
      return "Password too short";
    }

    if (userRepository.findByUsername(user.getUsername()) != null) {
      return "User Exists";
    }

    userRepository.save(user);
    return "Register Success";
  }

  @PostMapping("/reset-password")
  public String resetPassword(@RequestBody Map<String, String> request) {
    String username = request.get("username");
    String newPassword = request.get("newPassword");

    // 1. 先把 User 找出來
    User user = userRepository.findByUsername(username);

    // 2. 判斷是否存在
    if (user != null) {
      user.setPassword(newPassword);
      userRepository.save(user);
      return "Password Reset Success";
    } else {
      return "User not found";
    }
  }

  @PostMapping("/send-otp")
  public String sendOtp(@RequestBody Map<String, String> request) {
    String email = request.get("email");

    // 生成 6 位數隨機驗證碼
    String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));

    // 把 Email 和對應的驗證碼存起來，等下驗證用
    otpStorage.put(email, otp);

    try {
      // 呼叫 Service 發信
      emailService.sendOtpEmail(email, otp);
      return "OTP Sent Success";
    } catch (Exception e) {
      return "Error: " + e.getMessage();
    }
  }

  @PostMapping("/verify-otp")
  public String verifyOtp(@RequestBody Map<String, String> request) {
    String email = request.get("email");
    String userInputOtp = request.get("otp");

    if (otpStorage.containsKey(email) && otpStorage.get(email).equals(userInputOtp)) {
      otpStorage.remove(email); // 驗證成功就刪掉，避免重複使用
      return "Verify Success";
    }
    return "Invalid OTP";
  }
}
