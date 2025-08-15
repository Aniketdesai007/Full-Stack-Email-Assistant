package com.email.writer.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.email.writer.externalclass.EmailRequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EmailServiceGenerator {
	@Value("${gemini.api.url}")
	private String geminiApiUrl;
	@Value("${gemini.api.key}")
	private String geminiApiKey;
	
	
	private final WebClient webClient;
	
public	EmailServiceGenerator(WebClient.Builder webClientbBuilder){
		this.webClient=webClientbBuilder.build();
	}
	
	public String generateEmailReply(EmailRequest emailRequest) {
	

		

		//build prompt
		
		String prompt=buildPrompt(emailRequest);
		//craft a request
		
		Map<String, Object> requestBody=Map.of("contents",new Object[] {
				Map.of("parts",new Object[] {
						Map.of("text",prompt)
				})
		});
		//do request and get response
		
		String response=webClient.post().uri(geminiApiUrl+geminiApiKey).header("Content-Type", "application/json").bodyValue(requestBody).retrieve().bodyToMono(String.class).block();
				
		
		
		
		//return response
		
		return extractResponseContent(response);
		
		
	}
	
	public String extractResponseContent(String response) {
		try {
			
			ObjectMapper mapper=new ObjectMapper();
			JsonNode rootNode=mapper.readTree(response);
			return rootNode.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText();
			
		} catch (Exception e) {
			// TODO: handle exception
				return "email processing request : "+e.getLocalizedMessage();
		
		}
		
	}

	private String buildPrompt(EmailRequest emailRequest) {
		// TODO Auto-generated method stub
		StringBuilder promptBuilder=new StringBuilder();
		promptBuilder.append("Generate a professional email reply for following email content .Please dont generate a subject line.Only provide body");
		
		if (emailRequest.getTone()!=null && !emailRequest.getTone().isEmpty()) {
			promptBuilder.append("Use a ").append(emailRequest.getTone()).append(" tone.");
		}
		
		promptBuilder.append("\nOriginal Email \n").append(emailRequest.getEmailcontent());
		
		return promptBuilder.toString(); 
	}

}
