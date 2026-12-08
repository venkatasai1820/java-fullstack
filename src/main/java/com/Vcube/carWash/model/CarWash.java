package com.Vcube.carWash.model;

	import java.time.LocalDate;

	import jakarta.persistence.*;

	@Entity
	@Table(name = "car_wash_bookings")
	public class CarWash {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer bookingId;

	    private String customerName;

	    private String phoneNumber;

	    private String vehicleNumber;

	    private String vehicleType;

	    private String washPackage;

	    private LocalDate bookingDate;

	    private double price;

	    private String status;

	    public Integer getBookingId() {
	        return bookingId;
	    }

	    public void setBookingId(Integer bookingId) {
	        this.bookingId = bookingId;
	    }

	    public String getCustomerName() {
	        return customerName;
	    }

	    public void setCustomerName(String customerName) {
	        this.customerName = customerName;
	    }

	    public String getPhoneNumber() {
	        return phoneNumber;
	    }

	    public void setPhoneNumber(String phoneNumber) {
	        this.phoneNumber = phoneNumber;
	    }

	    public String getVehicleNumber() {
	        return vehicleNumber;
	    }

	    public void setVehicleNumber(String vehicleNumber) {
	        this.vehicleNumber = vehicleNumber;
	    }

	    public String getVehicleType() {
	        return vehicleType;
	    }

	    public void setVehicleType(String vehicleType) {
	        this.vehicleType = vehicleType;
	    }

	    public String getWashPackage() {
	        return washPackage;
	    }

	    public void setWashPackage(String washPackage) {
	        this.washPackage = washPackage;
	    }

	    public LocalDate getBookingDate() {
	        return bookingDate;
	    }

	    public void setBookingDate(LocalDate bookingDate) {
	        this.bookingDate = bookingDate;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
	}


