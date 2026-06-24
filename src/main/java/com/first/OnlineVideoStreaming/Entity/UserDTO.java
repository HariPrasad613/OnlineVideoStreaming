package com.first.OnlineVideoStreaming.Entity;

import java.util.List;
import lombok.Data;
import com.first.OnlineVideoStreaming.Entity.CategoryEntity;

public class UserDTO {


	    private String username;
	    private String password;
	    private String email;
		    private List<Integer> categoryIds;

	    public String getUsername() { 
	        return username;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public String getEmail() {  
	        return email;
	    }

	    public List<Integer> getCategoryIds() {  
	        return categoryIds;
	    }
	

}
