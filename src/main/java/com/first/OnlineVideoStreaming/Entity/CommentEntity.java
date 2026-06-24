package com.first.OnlineVideoStreaming.Entity;

import jakarta.persistence.Entity;
import lombok.Data;

//import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
@Entity
@Table(name="comments")
@Data
public class CommentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CommentId")
    private int id;
    @Column(name = "Content")
    private String content;
    @Column(name = "Author")
    private String author;



    public CommentEntity() {}

    public CommentEntity(String content, String author,UserEntity user, VideoEntity video) {
        this.content = content;
        this.author = author;
        
    }
}