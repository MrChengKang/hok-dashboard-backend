package com.ckang.game_stats_backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
// 注意：origins 後面不要加斜槓 "/"，有時會導致匹配失敗
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/matches")
public class TestController {

  @Autowired
  private GameMatchRepository repository;

  // ✅ 這裡改為空字串，因為上面已經定義了 /api/matches
  @GetMapping
  public List<GameMatch> getMyMatches(@RequestParam String username) {
    System.out.println("正在查詢用戶: " + username);
    // 確保你的 Repository 裡有 findByUsername
    return repository.findByUsername(username);
  }

  // 儲存新戰績 (路徑同樣是 /api/matches，但方法是 POST)
  @PostMapping
  public GameMatch saveMatch(@RequestBody GameMatch match) {
    System.out.println("儲存戰績，用戶: " + match.getUsername());
    match.setGame("Honor of Kings");
    return repository.save(match);
  }

  // 刪除戰績 (路徑是 /api/matches/{id})
  @DeleteMapping("/{id}")
  public void deleteMatch(@PathVariable Long id) {
    repository.deleteById(id);
  }

  // 在 TestController.java 中加入
  @PutMapping("/{id}")
  public GameMatch updateMatch(@PathVariable Long id, @RequestBody GameMatch updatedData) {
    return repository.findById(id).map(match -> {
      match.setHero(updatedData.getHero());
      match.setKda(updatedData.getKda());
      match.setResult(updatedData.getResult());
      match.setPosition(updatedData.getPosition());
      // 這裡確保資料庫裡的數據被更新
      return repository.save(match);
    }).orElseThrow(() -> new RuntimeException("找不到該戰績 ID: " + id));
  }
}