package com.ckang.game_stats_backend;

import jakarta.persistence.*;

@Entity
@Table(name = "matches")
public class GameMatch {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String hero;
  private String kda;
  private String result;
  private String game;
  private String time;
  private String position;
  private String username;

  // 空的構造函數 (JPA 必須)
  public GameMatch() {
  }

  // 帶參數的構造函數
  public GameMatch(String hero, String kda, String result, String game, String time, String position) {
    this.hero = hero;
    this.kda = kda;
    this.result = result;
    this.game = game;
    this.time = time;
    this.position = position;
    this.username = username;
  }

  // --- 所有 Getter (讓前端能看到資料) ---
  public Long getId() {
    return id;
  }

  public String getHero() {
    return hero;
  }

  public String getKda() {
    return kda;
  }

  public String getResult() {
    return result;
  }

  public String getGame() {
    return game;
  }

  public String getTime() {
    return time;
  }

  public String getPosition() {
    return position;
  }

  public String getUsername() {
    return username;
  }

  // --- 所有 Setter (讓後端能儲存資料) ---
  public void setId(Long id) {
    this.id = id;
  }

  public void setHero(String hero) {
    this.hero = hero;
  }

  public void setKda(String kda) {
    this.kda = kda;
  }

  public void setResult(String result) {
    this.result = result;
  }

  public void setGame(String game) {
    this.game = game;
  }

  public void setTime(String time) {
    this.time = time;
  }

  public void setPosition(String position) {
    this.position = position;
  }

  public void setUsername(String username) {
    this.username = username;
  }
}