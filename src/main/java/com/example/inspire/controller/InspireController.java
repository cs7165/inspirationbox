package com.example.inspire.controller;
import com.example.inspire.model.InspireEntry;
import com.example.inspire.service.InspireService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api")
public class InspireController {
 private final InspireService svc;
 public InspireController(InspireService svc){this.svc=svc;}
 @PostMapping("/add") public InspireEntry add(@Valid @RequestBody InspireEntry e){return svc.add(e);}
 @GetMapping("/all") public List<InspireEntry> all(){return svc.all();}
 @GetMapping("/mood/{m}") public InspireEntry byMood(@PathVariable String m){return svc.byMood(m).orElse(null);}
 @GetMapping("/random") public InspireEntry random(){return svc.random();}
 @GetMapping("/stats") public Map<String,Object> stats(){return svc.stats();}
}