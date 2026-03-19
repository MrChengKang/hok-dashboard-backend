package com.ckang.game_stats_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "matches")
@Data // 這會幫你自動生出 Getter/Setter
public class Match {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String hero;
  private String game;
  private String result;
  private String kda;
  private String damageDealt;
  private String goldEarned;
  private String time;
}