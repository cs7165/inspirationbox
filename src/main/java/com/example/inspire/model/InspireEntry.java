package com.example.inspire.model;
import jakarta.validation.constraints.*;import java.time.*;import java.util.*;
public class InspireEntry {
 private String id=UUID.randomUUID().toString();
 @NotBlank private String title;
 private String mood;
 @Min(1) @Max(10) private int creativity;
 private String message;
 private List<String> tags;
 private LocalDateTime createdAt=LocalDateTime.now();
 public String getId(){return id;}
 public String getTitle(){return title;} public void setTitle(String t){title=t;}
 public String getMood(){return mood;} public void setMood(String m){mood=m;}
 public int getCreativity(){return creativity;} public void setCreativity(int c){creativity=c;}
 public String getMessage(){return message;} public void setMessage(String m){message=m;}
 public List<String> getTags(){return tags;} public void setTags(List<String> t){tags=t;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}