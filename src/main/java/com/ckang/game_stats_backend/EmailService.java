package com.ckang.game_stats_backend; // 確保 package 名稱跟你的專案一致

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

  public EmailService() {
    System.out.println("================================");
    System.out.println("🚀 [系統訊息] EmailService 初始化成功！");
    System.out.println("================================");
  }

  @Autowired
  private JavaMailSender mailSender;

  public void sendOtpEmail(String toEmail, String otp) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom("chengkanghow0715@gmail.com"); // 跟 properties 一樣
    message.setTo(toEmail);
    message.setSubject("【HOK Dashboard】驗證碼確認");
    message.setText("您好，\n\n您的帳號驗證碼為：" + otp + "\n\n請在 5 分鐘內輸入。如果是本人操作，請忽略此信。");

    mailSender.send(message);
  }
}