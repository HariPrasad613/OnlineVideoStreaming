package com.first.OnlineVideoStreaming.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.first.OnlineVideoStreaming.Entity.CommentEntity;
import com.first.OnlineVideoStreaming.Service.CommentService;

@RestController
@RequestMapping("/comments")
public class CommentController {
	@Autowired
    private CommentService commentService;

    @GetMapping("/all")
    public List<CommentEntity> getAllComments() {
        return commentService.getAllComments();
    }

//    // Get comments by video ID
//    @GetMapping("/video/{videoId}")
//    public List<CommentEntity> getCommentsByVideo(@PathVariable int videoId) {
//        return commentService.getCommentsByVideo(videoId);
//    }

    // Get a specific comment by ID
    @GetMapping("/{id}")
    public CommentEntity getCommentById(@PathVariable int id) {
        return commentService.getCommentById(id);
    }

    @PostMapping("/add")
    public String addComment(@RequestBody CommentEntity comment) {
        return commentService.addComment(comment);
    }

    @PutMapping("/update/{id}")
    public String updateComment(@RequestBody CommentEntity comment, @PathVariable int id) {
        return commentService.updateComment(id, comment);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteComment(@PathVariable int id) {
        return commentService.deleteComment(id);
    }

}
