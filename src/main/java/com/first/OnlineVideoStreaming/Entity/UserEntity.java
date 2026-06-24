package com.first.OnlineVideoStreaming.Entity;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class UserEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="user_id")
    private int userId;

    @Column(name="username")
    private String username;

    @Column(name="password")
    private String password;	

    @Column(name="email")
    private String email;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinTable(
        name = "user_category",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<CategoryEntity> categories = new ArrayList<>();

	public UserEntity() {
		
		// TODO Auto-generated constructor stub
	}
	 public UserEntity(String username, String password, String email) {
	        this.username = username;
	        this.password = password;
	        this.email = email;
	    }
    public void addCategory(CategoryEntity category) {
        this.categories.add(category);
        category.getUsers().add(this);
    }

    public void removeCategory(CategoryEntity category) {
        this.categories.remove(category);
        category.getUsers().remove(this);
    }

}