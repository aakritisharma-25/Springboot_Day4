package com.example.demo;



@RestController
public class ProctuctController {
	@GetMapping("/product")
	public String getProduct() {
		return "Lapton Price = ruppes -65000";
	}
}
