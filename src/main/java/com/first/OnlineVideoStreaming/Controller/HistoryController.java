package com.first.OnlineVideoStreaming.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.first.OnlineVideoStreaming.Entity.HistoryEntity;
import com.first.OnlineVideoStreaming.Service.HistoryService;
@RestController
@RequestMapping("/history")
public class HistoryController {
	@Autowired
    private HistoryService historyService;

    @GetMapping("/user/{userId}")
    public List<HistoryEntity> getHistoryByUser(@PathVariable int userId) {
        return historyService.getHistoryByUserId(userId);
    }

    @PostMapping("/add")
    public String addHistory(@RequestBody HistoryEntity history) {
        return historyService.addHistory(history);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteHistory(@PathVariable int id) {
        return historyService.deleteHistory(id);
    }
    @PostMapping("/{userId}/history")
    public HistoryEntity addHistoryToUser(@RequestBody HistoryEntity hrdata) {
        return historyService.addHistoryToUser(hrdata);
    }

}
