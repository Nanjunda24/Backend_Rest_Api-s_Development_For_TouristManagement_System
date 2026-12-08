package com.telusko.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.exception.TouristNotFoundException;
import com.telusko.model.Tourist;
import com.telusko.repo.TouristRepo;

@Service
public class TouristServiceImp implements ITourist  {
      
	@Autowired  
	private TouristRepo repo;
	
	@Override
	public String registerTourist(Tourist tourist) {
		Tourist tour = repo.save(tourist);   // it will save and give the object back ;
		return "Tourist info registerred with id : "+tour.getTId();
	}

	@Override
	public Tourist fetchTouristById(Integer id) throws TouristNotFoundException {
		    
//		Optional<Tourist> optional = repo.findById(id);
//		if(optional.isPresent()) {
//			return optional.get();
//		}
//		else {
//			throw new TouristNotFoundException("Tourist with given id not found");
//		}
		
//		or 
		
		return repo.findById(id).orElseThrow(()->new TouristNotFoundException("Tourist with given id not found"));

	}

	@Override
	public List<Tourist> fetchAllTouristInfo() {
		
		
		List<Tourist> ls = repo.findAll();
		
		return ls;
	}
	
	@Override
	public String updateTourist(Tourist tourist)
	{
		Optional<Tourist> optional = repo.findById(tourist.getTId());
		
		if(optional.isPresent())
		{
			
			repo.save(tourist);
			return "Tourist data update successfull for the id : "+tourist.getTId();
			
		}
		
		else 
		{
			return "tourist with Id "+tourist.getTId()+"not found";
			
		}
	}
	
	@Override
	public String updateTouristByBudget(Integer id, Double budget) throws TouristNotFoundException {
		
		Optional<Tourist> optional = repo.findById(id);
		
		if(optional.isPresent()) {
			
			Tourist tour = optional.get();
			
			tour.setTBudget(budget);
			
			repo.save(tour);
			
			return "Budget update successful for the given id : "+id;	
		}
		else {
			throw new TouristNotFoundException("Touris not found fot he goven id");
		}
		
		
	}
		
		@Override
		public String deleteTourist(Integer id){
			Optional<Tourist> n = repo.findById(id);
			
			if(n.isPresent()) {
				repo.deleteById(id);
				return "Tourist deleted with the id : "+id; 
			}
			else {
				return "No tourist present with the id : "+id;
			}
	}
		
	}
	
	
