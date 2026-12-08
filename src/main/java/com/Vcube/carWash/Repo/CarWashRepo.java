package com.Vcube.carWash.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Vcube.carWash.model.CarWash;

	@Repository
	public interface CarWashRepo
	        extends JpaRepository<CarWash, Integer> {

	}


