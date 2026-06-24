package com.first.OnlineVideoStreaming.Controller;

import java.util.List;
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.first.OnlineVideoStreaming.Entity.UserDTO;
import com.first.OnlineVideoStreaming.Entity.UserEntity;
import com.first.OnlineVideoStreaming.Service.UserService;
 @RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/all")
    public List<UserEntity> getAllUsers() {
        return userService.fetchAllUsers();
    }

    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable int id) {
        return userService.fetchUserById(id);
    }

    @PostMapping("/add")
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userService.createUser(user);
    }

    @PutMapping("/update/{id}")
    public String updateUser(@RequestBody UserEntity user, @PathVariable int id) {
        return userService.updateUser(user, id);
    }

    
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        return userService.deleteUserById(id);
    }  
    @PostMapping("/smtp")
    public String  sendMail(@RequestParam String receiver,@RequestParam String subject,@RequestParam String content) {
  	  return  userService.saveSmtpData(receiver,subject,content);
     }
     
    @GetMapping("/fetchpaginationrecords")
    public List<UserEntity> fetchPaginatedUsers(@RequestParam int pageno,@RequestParam int pagesize,@RequestParam String sortname){
 	
 	   return userService.getSortedRecords(pageno,pagesize,sortname);
    }
    @PostMapping("/assign-categories")
    public String assignCategories(@RequestBody UserDTO user) {
        return userService.category(user.getUsername(), user.getPassword(),user.getEmail(),user.getCategoryIds());
    }

    @GetMapping("/username/startsWith/{prefix}")
    public List<UserEntity> getUsersByUsernameStartingWith(@PathVariable String prefix) {
        return userService.getUsersByUsernameStartingWith(prefix);
    }

    @GetMapping("/username/endsWith/{suffix}")
    public List<UserEntity> getUsersByUsernameEndingWith(@PathVariable String suffix) {
        return userService.getUsersByUsernameEndingWith(suffix);
    }

    @GetMapping("/username/contains/{substring}")
    public List<UserEntity> getUsersByUsernameContaining(@PathVariable String substring) {
        return userService.getUsersByUsernameContaining(substring);
    }

    @GetMapping("/username/notContains/{substring}")
    public List<UserEntity> getUsersByUsernameNotContaining(@PathVariable String substring) {
        return userService.getUsersByUsernameNotContaining(substring);
    }
}
