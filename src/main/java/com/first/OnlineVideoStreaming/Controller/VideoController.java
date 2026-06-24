package com.first.OnlineVideoStreaming.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.first.OnlineVideoStreaming.Entity.VideoEntity;
import com.first.OnlineVideoStreaming.Service.VideoService;

@RestController
@RequestMapping("/videos")
public class VideoController {

	    @Autowired
	    private VideoService videoService;

	    @GetMapping("/all")
	    public List<VideoEntity> getAllVideos() {
	        return videoService.getAllVideos();
	    }

	    @GetMapping("/{id}")
	    public VideoEntity getVideoById(@PathVariable int id) {
	        return videoService.getVideoById(id);
	    }

	    @PostMapping("/add")
	    public String addVideo(@RequestBody VideoEntity video) {
	        return videoService.addVideo(video);
	    }

	    @PutMapping("/update/{id}")
	    public String updateVideo(@RequestBody VideoEntity video, @PathVariable int id) {
	        return videoService.updateVideo(video, id);
	    }

	    @DeleteMapping("/delete/{id}")
	    public String deleteVideo(@PathVariable int id) {
	        return videoService.deleteVideo(id);
	    }
}
