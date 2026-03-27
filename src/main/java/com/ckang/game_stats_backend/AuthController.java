package com.ckang.game_stats_backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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

  @Autowired
  private PasswordEncoder passwordEncoder;

  private Map<String, String> otpStorage = new HashMap<>();

  @PostMapping("/login")
  public String login(@RequestBody User loginRequest) {
    // 修正後的 map 語法
    return userRepository.findByUsername(loginRequest.getUsername())
        .map(user -> {
          if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return "Login Success!";
          } else {
            return "Invalid Password!";
          }
        })
        .orElse("User not found!");
  }

  @PostMapping("/register")
  public String register(@RequestBody User user) {
    if (userRepository.findByUsername(user.getUsername()).isPresent()) {
      return "Username already exists!";
    }
    // 加密後存入
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    userRepository.save(user);
    return "Register Success!";
  }

  @PostMapping("/reset-password")
  public String resetPassword(@RequestBody Map<String, String> request) {
    String username = request.get("username");
    String newPassword = request.get("newPassword");

    // 🔴 這裡要用 Optional 處理或是判斷是否存在
    return userRepository.findByUsername(username)
        .map(user -> {
          // 重設密碼也必須加密！不然會登入失敗
          user.setPassword(passwordEncoder.encode(newPassword));
          userRepository.save(user);
          return "Password Reset Success";
        })
        .orElse("User not found");
  }

  @PostMapping("/send-otp")
  public String sendOtp(@RequestBody Map<String, String> request) {
    String email = request.get("email");
    String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));
    otpStorage.put(email, otp);
    try {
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
      otpStorage.remove(email);
      return "Verify Success";
    }
    return "Invalid OTP";
  }
}