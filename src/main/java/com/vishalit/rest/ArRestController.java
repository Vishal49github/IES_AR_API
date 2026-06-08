package com.vishalit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vishalit.bindings.App;
import com.vishalit.service.ArService;

@RestController
@RequestMapping("")
public class ArRestController {

	@Autowired
	public ArService arService;
	
	@PostMapping("/app")
	public ResponseEntity<String> createApp(@RequestBody App app){
		String status =arService.createApplication(app);
		
		return new ResponseEntity<>(status,HttpStatus.OK);
	}
	
	@GetMapping("/aaps/{userId}")
	public List<App> getApps(@PathVariable Integer userId){
		return arService.featchApps(userId);
	}
}
