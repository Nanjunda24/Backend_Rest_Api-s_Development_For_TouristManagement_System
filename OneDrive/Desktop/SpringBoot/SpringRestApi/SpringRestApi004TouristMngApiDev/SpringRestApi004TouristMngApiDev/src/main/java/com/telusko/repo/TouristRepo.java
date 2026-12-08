package com.telusko.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telusko.model.Tourist;

public interface TouristRepo extends JpaRepository<Tourist,Integer> {

}
