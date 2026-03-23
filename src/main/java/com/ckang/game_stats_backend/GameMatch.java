package com.ckang.game_stats_backend;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "matches") // 確保對應到 MySQL 的 matches 表格
@Data
public class GameMatch { // 🔴 確保這裡是 GameMatch
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String hero;
  private String game;
  private String result;
  private String kda;
  private String position;
  private String username;

  // 🔴 讓資料庫自動填入時間，並強制轉換成前端看得懂的格式
  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  @JsonProperty("createdAt")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kuala_Lumpur")
  private LocalDateTime createdAt;

  // 🔴 終極保底：如果 JPA 沒抓到，強制給現在時間，絕對不准回傳 null！
  @JsonProperty("createdAt")
  public LocalDateTime getCreatedAt() {
    if (this.createdAt == null) {
      return LocalDateTime.now();
    }
    return this.createdAt;
  }
}