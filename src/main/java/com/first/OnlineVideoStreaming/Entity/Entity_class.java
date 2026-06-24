package com.first.OnlineVideoStreaming.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Entity_class {
//	@JsonProperty("user_name")
//	private String name;
//	@JsonProperty("user_email")
	private String email;
	@JsonIgnore
	private String password;
	public Entity_class() {
		
	}
//	public Entity_class(String name, String email, String password) {
//		super();
//		this.setName(name);
//		this.setEmail(email);
//		this.setPassword(password);
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getPassword() {
//		return password;
//	}
//	public void setPassword(String password) {
//		this.password = password;
//	}
	private String id;
	private String name;
	private String designation;
	public Entity_class(String name, String id, String designation) {
		super();
		this.name = name;
		this.id = id;
		this.designation = designation;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}

	
}
