package com.first.OnlineVideoStreaming.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
@Service
public class ServiceClass {
	  public String getString()
	  {
		  return "SKCET";
	  }
	  @Value("${Weather.api.org}")
	  private String apiKey;
	public String getWeather(String cityName)
	  {
		 
		String url=UriComponentsBuilder.fromUriString("http://api.openweathermap.org/data/2.5/weather")
				  .queryParam("q",cityName)
				  .queryParam("appid",apiKey)
				  .build()
				  .toUriString();
				  RestTemplate restTemplate=new RestTemplate();
				  return restTemplate.getForObject(url,String.class);
	  }

	public static void main(String[] args) {
		
		String url ="jdbc:mysql://localhost:3306/video_streaming_db";
		String username = "root";
		String password = "root";
		
		try(Connection con = DriverManager.getConnection(url, username, password)){
			
			if(con!=null) {
				
				
				System.out.println("Connection established successfully in video");
			}
			else {
				System.out.println("Connection not established");

			}
			
			
			
		}catch(SQLException exp) {
			
			System.out.println("Failed to connect db"+exp.getMessage());
			
		}
		
	}
	

}
