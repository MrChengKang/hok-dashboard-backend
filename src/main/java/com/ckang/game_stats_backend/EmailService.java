package com.ckang.game_stats_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

  @Autowired
  private JavaMailSender mailSender;

  public void sendOtpEmail(String toEmail, String otp) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom("chengkanghow0715@gmail.com");
    message.setTo(toEmail);
    message.setSubject("【HOK Dashboard】您的身份驗證碼");
    message.setText("您的驗證碼為：" + otp + "\n\n請在 5 分鐘內完成驗證。如果是本人操作，請忽略此郵件。");

    mailSender.send(message);
  }
}