package com.first.OnlineVideoStreaming.Service;

import java.util.ArrayList;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.first.OnlineVideoStreaming.Entity.CategoryEntity;
import com.first.OnlineVideoStreaming.Entity.SMTPENTITY;
import com.first.OnlineVideoStreaming.Entity.UserEntity;
import com.first.OnlineVideoStreaming.repository.CategoryRepository;
import com.first.OnlineVideoStreaming.repository.SmtpRepo;
import com.first.OnlineVideoStreaming.repository.UserRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
@Service
public class UserService {
	@Autowired
    private UserRepository userRepository;
//	public static void main(String[] args) {
//        String url = "jdbc:mysql://localhost:3306/video_streaming_db";
//        String username = "root";
//        String password = "root";
//
//        try (Connection con = DriverManager.getConnection(url, username, password)) {
//            if (con != null) {
//                System.out.println("Connection established successfully");
//            } else {
//                System.out.println("Connection not established");
//            }
//        } catch (SQLException exp) {
//            System.out.println("Failed to connect to DB: " + exp.getMessage());
//        }
//    }

    public List<UserEntity> fetchAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity fetchUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    public UserEntity createUser(UserEntity user) {
        return userRepository.save(user);
    }
    public String updateUser(UserEntity user, int id) {
        if (userRepository.existsById(id)) {
            userRepository.save(user);
            return "Updated!";
        }
        return "User doesn't exist!";
    }

    public String deleteUserById(int id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User deleted successfully";
        } else {
            return "User not found!";
        }
    }
    
  
    @Autowired
    JavaMailSender sender;
    @Autowired 
    SmtpRepo smtpRepo;
    public String saveSmtpData(String receiver, String subject, String content) {
		try {
			 
			MimeMessage msg = sender.createMimeMessage(); 
			
			MimeMessageHelper msgHelper = new MimeMessageHelper(msg);
			
			msgHelper.setTo(receiver);
			msgHelper.setSubject(subject);
			msgHelper.setText(content);
			sender.send(msg);
			
			SMTPENTITY entity = new SMTPENTITY();
			entity.setReceiver(receiver);
			entity.setSubject(subject);
			entity.setContent(content);
			smtpRepo.save(entity);
			
			return "Mail sent Successfully";
			
		}catch(MessagingException e) {
			return "Mail not send"+e.getMessage();
		}
 
    }

	public List<UserEntity> getSortedRecords(int pageno, int pagesize, String sortname) {
		// TODO Auto-generated method stub
Pageable page = PageRequest.of(pageno, pagesize, Sort.by(sortname).ascending());
		
		return userRepository.findAll(page).getContent();
	}
	
    
    @Autowired
    private CategoryRepository categoryRepository;

    public String category(String username, String password, String email, List<Integer> categoryIds) {
    
    	Optional<UserEntity> userOptional = userRepository.findByUsername(username);
        UserEntity user;
        
        if (userOptional.isPresent()) {
            user = userOptional.get();
        } else {
            user = new UserEntity(username, password, email);
        }

        for (Integer categoryId : categoryIds) {
            CategoryEntity category = categoryRepository.findById(categoryId).orElse(null);
            if (category != null) {
                user.addCategory(category);
            }
        }

        userRepository.save(user);

        return "User registered/updated and categories assigned successfully!";
    }
    
    public List<UserEntity> getUsersByUsernameStartingWith(String prefix) {
        return userRepository.findByUsernameStartingWith(prefix);
    }

    public List<UserEntity> getUsersByUsernameEndingWith(String suffix) {
        return userRepository.findByUsernameEndingWith(suffix);
    }

    public List<UserEntity> getUsersByUsernameContaining(String substring) {
        return userRepository.findByUsernameContaining(substring);
    }

    public List<UserEntity> getUsersByUsernameNotContaining(String substring) {
        return userRepository.findByUsernameNotContaining(substring);
    }

    
}
