package com.ckang.game_stats_backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired
  private UserRepository userRepository;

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
    // 👈 後端二次檢查：防止惡意調用 API
    if (user.getPassword() == null || user.getPassword().length() < 8) {
      return "Password too short";
    }

    if (userRepository.findByUsername(user.getUsername()) != null) {
      return "User Exists";
    }

    userRepository.save(user);
    return "Register Success";
  }
}