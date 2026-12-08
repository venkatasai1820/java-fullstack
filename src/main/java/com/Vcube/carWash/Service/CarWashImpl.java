package com.Vcube.carWash.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Vcube.carWash.Repo.CarWashRepo;
import com.Vcube.carWash.model.CarWash;

	@Service
	public class CarWashImpl implements CarWashService {

	    private final CarWashRepo carWashRepo;

	    public CarWashImpl(CarWashRepo carWashRepo) {
	        this.carWashRepo = carWashRepo;
	    }

	    @Override
	    public CarWash saveBooking(CarWash c) {
	        return carWashRepo.save(c);
	    }

	    @Override
	    public CarWash getBooking(Integer id) {

	        return carWashRepo.findById(id)
	                .orElseThrow(() ->
	                    new ResponseStatusException(
	                        HttpStatus.NOT_FOUND,
	                        "Booking not found with ID: " + id
	                    )
	                );
	    }

	    @Override
	    public List<CarWash> getAllBookings() {
	        return carWashRepo.findAll();
	    }

	    @Override
	    public CarWash updateBooking(Integer id, CarWash c) {

	        CarWash existing = getBooking(id);

	        existing.setCustomerName(c.getCustomerName());
	        existing.setPhoneNumber(c.getPhoneNumber());
	        existing.setVehicleNumber(c.getVehicleNumber());
	        existing.setVehicleType(c.getVehicleType());
	        existing.setWashPackage(c.getWashPackage());
	        existing.setBookingDate(c.getBookingDate());
	        existing.setPrice(c.getPrice());
	        existing.setStatus(c.getStatus());

	        return carWashRepo.save(existing);
	    }

	    @Override
	    public void deleteBooking(Integer id) {

	        CarWash existing = getBooking(id);

	        carWashRepo.delete(existing);
	    }
	}

