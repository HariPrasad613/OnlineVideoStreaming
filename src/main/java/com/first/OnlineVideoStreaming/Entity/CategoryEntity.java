package com.first.OnlineVideoStreaming.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
 @Table(name="categories")
@Data
public class CategoryEntity {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @Column(name = "category_name")
	    private String name;

	    @ManyToMany(mappedBy="categories", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	    private List<UserEntity> users=new ArrayList<>();
	    public CategoryEntity() {
	    }
	    public CategoryEntity(String name) {
	    	this.name = name;
	    }
	    

	    public void addUser(UserEntity user) {
	        this.users.add(user);
	        user.getCategories().add(this);
	    }

	    public void removeUser(UserEntity user) {
	        this.users.remove(user);
	        user.getCategories().remove(this);
	    }
}
