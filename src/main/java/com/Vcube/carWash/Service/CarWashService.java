package com.Vcube.carWash.Service;



	import java.util.List;

	import com.Vcube.carWash.model.CarWash;

	public interface CarWashService {

	    CarWash saveBooking(CarWash c);

	    CarWash getBooking(Integer id);

	    List<CarWash> getAllBookings();

	    CarWash updateBooking(Integer id, CarWash c);

	    void deleteBooking(Integer id);
	}

