package com.first.OnlineVideoStreaming.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.first.OnlineVideoStreaming.Entity.CommentEntity;
//import com.first.OnlineVideoStreaming.Entity.VideoEntity;
import com.first.OnlineVideoStreaming.repository.CommentRepository;
//import com.first.OnlineVideoStreaming.repository.VideoRepository;
import java.util.List;
//import java.util.Optional;
@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    public List<CommentEntity> getAllComments() {
        return commentRepository.findAll();
    }

    public CommentEntity getCommentById(int id) {
        return commentRepository.findById(id).orElse(null);
    }


    public String addComment(CommentEntity comment) {
//    	 int videoId = comment.getVideo().getId(); // Get video ID
//    	    VideoEntity video = videoRepository.findById(videoId).orElse(null);
//
//    	    if (video == null) {
//    	        return "Video not found! Cannot add comment.";
//    	    }
//
//    	    comment.setVideo(video);
//    	    commentRepository.save(comment);
        commentRepository.save(comment);
        return "Comment added successfully!";
    }

    public String updateComment(int id, CommentEntity updatedComment) {
        if (commentRepository.existsById(id)) {
            updatedComment.setId(id);
            commentRepository.save(updatedComment);
            return "Comment updated successfully!";
        }
        return "Comment not found!";
    }

    public String deleteComment(int id) {
        if (commentRepository.existsById(id)) {
            commentRepository.deleteById(id);
            return "Comment deleted successfully!";
        }
        return "Comment not found!";
    }

	

}
