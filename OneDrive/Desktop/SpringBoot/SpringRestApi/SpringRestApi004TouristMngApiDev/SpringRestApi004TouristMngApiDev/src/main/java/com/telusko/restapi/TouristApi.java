package com.telukso.restapi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.model.Tourist;
import com.telusko.services.TouristServiceImp;

@RestController    // @Cotntroller +  @ResponseBody = @RestController
@RequestMapping("/TouristApp")
public class TouristApi {
	
	@Autowired
	private TouristServiceImp service;
	
	@PostMapping("/regTourist")
	public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist) {
		
		String response = service.registerTourist(tourist);
		
		return new ResponseEntity<String>(response,HttpStatus.CREATED);
	}
	
	@GetMapping("/getTourist/{id}")
	public ResponseEntity<?> getTourist(@PathVariable("id") Integer id)
	{    
		try {
			Tourist tourist = service.fetchTouristById(id);
			return new ResponseEntity<Tourist>(tourist,HttpStatus.OK);
		}
		
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@GetMapping("/AllTouristInfo")
	public ResponseEntity<?> getAllTouristInfo(){
		try {  // handling exception like this not recommended , We have to handle exception gloabally
			List<Tourist> ls = service.fetchAllTouristInfo();
			return new ResponseEntity<List>(ls,HttpStatus.OK);
		}
		catch(Exception e) {
			return new ResponseEntity<String>("Some problem in fetch",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@PutMapping("/updateTourist")
	public ResponseEntity<String> updateTouristInfo(@RequestBody Tourist tourist) {
		
		try {
			
		String tourist2 = service.updateTourist(tourist);
		
		return new ResponseEntity<String>(tourist2,HttpStatus.OK);
		}
		catch(Exception e) {
			
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@PatchMapping("/UpdateTouristBudget/{id}/{budget}")
	public ResponseEntity<String> updateBudget(@PathVariable("id") Integer id, @PathVariable("budget") Double budget) {
		
		try {
			
			String status =  service.updateTouristByBudget(id,budget);
			return new ResponseEntity<String>(status,HttpStatus.BAD_REQUEST);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@DeleteMapping("/deleteTourist/{id}")
	public ResponseEntity<String> deleteTouristById(@PathVariable("id") Integer id){
		
		try {
		String status = service.deleteTourist(id);
		
		return new ResponseEntity<String>(status,HttpStatus.OK);
	}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	
	}
}
