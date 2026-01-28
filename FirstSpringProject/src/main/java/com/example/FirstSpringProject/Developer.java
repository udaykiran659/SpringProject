package com.example.FirstSpringProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer {
	@Autowired
	Laptop laptop;
	
	@Autowired
	public Developer(Laptop laptop) {
		this.laptop=laptop;
	}
//	public Laptop getLaptop() {
//		return laptop;
//	}
//	@Autowired
//	public void setLaptop(Laptop laptop) {
//		this.laptop = laptop;
//	}
	void develop() {
		System.out.println("Developer is developing an awesome application"+ laptop.name);
	}
}