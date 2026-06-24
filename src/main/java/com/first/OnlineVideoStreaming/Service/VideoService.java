package com.first.OnlineVideoStreaming.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.first.OnlineVideoStreaming.Entity.VideoEntity;
import com.first.OnlineVideoStreaming.repository.VideoRepository;
@Service
public class VideoService {
	 @Autowired
	    private VideoRepository videoRepository;

	    public List<VideoEntity> getAllVideos() {
	        return videoRepository.findAll();
	    }

	    public VideoEntity getVideoById(int id) {
	        return videoRepository.findById(id).orElse(null);
	    }

	    public String addVideo(VideoEntity video) {
	        videoRepository.save(video);
	        return "Video added successfully!";
	    }

	    public String updateVideo(VideoEntity video, int id) {
	        if (videoRepository.existsById(id)) {
	            video.setId(id); // Ensure the ID remains unchanged
	            videoRepository.save(video);
	            return "Video updated successfully!";
	        }
	        return "Video not found!";
	    }

	    public String deleteVideo(int id) {
	        if (videoRepository.existsById(id)) {
	            videoRepository.deleteById(id);
	            return "Video deleted successfully!";
	        }
	        return "Video not found!";
	    }
}
