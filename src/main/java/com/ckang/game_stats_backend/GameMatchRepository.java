package com.ckang.game_stats_backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GameMatchRepository extends JpaRepository<GameMatch, Long> {
  List<GameMatch> findByUsername(String username);
}