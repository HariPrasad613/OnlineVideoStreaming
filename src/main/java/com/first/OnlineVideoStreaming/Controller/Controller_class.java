//package com.first.OnlineVideoStreaming.Controller;
//
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.UrlResource;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//
//@RestController
//public class Controller_class {
//
//    private static final String VIDEO_DIRECTORY = "videos/";
//    @GetMapping("/video")
//    public ResponseEntity<Resource> getVideo(@RequestParam String name) {
//        try {
//            Path videoPath = Paths.get(VIDEO_DIRECTORY + name).toAbsolutePath();
//            Resource video = new UrlResource(videoPath.toUri());
//
//            if (video.exists() || video.isReadable()) {
//                return ResponseEntity.ok()
//                        .header(HttpHeaders.CONTENT_TYPE, "video/mp4")
//                        .body(video);
//            } else {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//        }
//    }
//}

package com.first.OnlineVideoStreaming.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.first.OnlineVideoStreaming.Entity.Entity_class;
import com.first.OnlineVideoStreaming.Service.ServiceClass;

@RestController
@Component
public class Controller_class {
	private String apikey;
	@Autowired
	private ServiceClass service;
	@Value("${app.username}")
   private String name;
	@Value("${app.timeout}")
   private int timeout;
//   public void getDetails()
//   {
//	   System.out.println("name: "+name);
//	   System.out.println("timeout: "+timeout);
//   }
	
//   @GetMapping("/serv")
//   public String getDev()
//   {
//	   return serv.getString();
//   }
//	@GetMapping("/user")
//	public Entity_class getUser() {
//		Entity_class object1=new Entity_class("Hari","hariprasadsrivi2006@gmail.com","hari@123");
//		return object1;
//	}
//	@GetMapping("/login")
//	public Entity_class getuser1()
//	{
//		Entity_class object2=new Entity_class();
//		object2.setName("727723EUIT063");
//		object2.setEmail("HariPrasad");
//		object2.setPassword("hari@123");
//		return object2;
//	}
//	@GetMapping("/login")
//	public Entity_class getUser1()
//	{
//		Entity_class object2=new Entity_class();
//		object2.setId("1234556");
//		object2.setName("Naveen");
//		object2.setDesignation("Develeoper");
//		return object2;
//	}
//	@Value("${Weather.api.org}")
//	private String apiKey;
//	@GetMapping("/weather")
//	public String getWeather(@RequestParam String city)
//	{
//		return service.getWeather(city);
//	}
	@GetMapping("/fetchName")
	
	public String getName()
	{
		return "Welcome to IT-A";
	}
	
}
