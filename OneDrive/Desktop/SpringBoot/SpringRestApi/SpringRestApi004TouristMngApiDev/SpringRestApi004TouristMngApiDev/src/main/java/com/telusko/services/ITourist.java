package com.telusko.services;

import java.util.List;

import com.telusko.exception.TouristNotFoundException;
import com.telusko.model.Tourist;

public interface ITourist {
	
	public String registerTourist(Tourist tourist);
	
	public Tourist fetchTouristById(Integer id) throws TouristNotFoundException;
	
	public List<Tourist> fetchAllTouristInfo();
	
	public String updateTourist(Tourist tourist);
	
	public String deleteTourist(Integer id);
	
	public String updateTouristByBudget(Integer id,Double budget) throws TouristNotFoundException;

}
