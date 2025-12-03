package com.example.inspire.service;
import com.example.inspire.model.InspireEntry;
import org.springframework.stereotype.Service;
import java.util.*;import java.util.concurrent.*;import java.util.stream.*;
@Service
public class InspireService {
 private final Map<String,InspireEntry> db=new ConcurrentHashMap<>();
 public InspireEntry add(InspireEntry e){db.put(e.getId(),e);return e;}
 public List<InspireEntry> all(){return new ArrayList<>(db.values());}
 public Optional<InspireEntry> byMood(String mood){return db.values().stream().filter(e->mood.equalsIgnoreCase(e.getMood())).findFirst();}
 public InspireEntry random(){ return db.values().stream().findAny().orElse(null);}
 public Map<String,Object> stats(){
  double avg=db.values().stream().mapToInt(InspireEntry::getCreativity).average().orElse(0);
  return Map.of("total",db.size(),"avgCreativity",avg);
 }
}