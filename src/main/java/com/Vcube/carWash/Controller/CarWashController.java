package com.Vcube.carWash.Controller;



	import java.util.List;

	import org.springframework.web.bind.annotation.*;

	import com.Vcube.carWash.Service.CarWashService;
	import com.Vcube.carWash.model.CarWash;
	
@CrossOrigin(origins = {"http://localhost:5173/","http://localhost:5174"})
	@RestController
	@RequestMapping("/CarWash")
	public class CarWashController {

	    private final CarWashService carWashService;

	    public CarWashController(CarWashService carWashService) {
	        this.carWashService = carWashService;
	    }

	    // Create booking
	    @PostMapping("/createBooking")
	    public CarWash createBooking(@RequestBody CarWash c) {

	        return carWashService.saveBooking(c);
	    }

	    // Get all bookings
	    @GetMapping("/getAllBookings")
	    public List<CarWash> getAllBookings() {

	        return carWashService.getAllBookings();
	    }

	    // Get booking by ID
	    @GetMapping("/getBooking/{id}")
	    public CarWash getBooking(@PathVariable Integer id) {

	        return carWashService.getBooking(id);
	    }

	    // Update booking
	    @PutMapping("/updateBooking/{id}")
	    public CarWash updateBooking(
	            @PathVariable Integer id,
	            @RequestBody CarWash c) {

	        return carWashService.updateBooking(id, c);
	    }

	    // Delete booking
	    @DeleteMapping("/deleteBooking/{id}")
	    public String deleteBooking(@PathVariable Integer id) {

	        carWashService.deleteBooking(id);

	        return "Car Wash Booking Deleted Successfully!";
	    }
	}

