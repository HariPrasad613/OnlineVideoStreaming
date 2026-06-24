package com.first.OnlineVideoStreaming.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="history")
@Data
public class HistoryEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HistoryId")
	private int id;
	
	
	@Column(name = "WatchedAt")
	private String watchedAt;
	@ManyToOne
	@JoinColumn(name = "video_id")
	private VideoEntity video;  
	@ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;  

    public HistoryEntity() {}

    public HistoryEntity(UserEntity user, VideoEntity video, String watchedAt) {
        this.user = user;
        this.video = video;
        this.watchedAt = watchedAt;
    }
}
