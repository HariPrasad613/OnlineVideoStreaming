package com.first.OnlineVideoStreaming.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name="Videos")
@Data
public class VideoEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="VideoID")
    private int id;
    @Column(name = "Title")
    
    private String title;
    @Column(name = "Description")

    private String description;

    @Column(name = "Url")

    private String url;


    @OneToMany(mappedBy = "video", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<HistoryEntity> historyRecords;  

    public VideoEntity() {}

    public VideoEntity(String title, String description, String url) {
        this.title = title;
        this.description = description;
        this.url = url;
    }
    
}
