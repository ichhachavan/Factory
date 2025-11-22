package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Factory.FactoryObject;
import com.example.demo.service.DocumentService;



@RestController
public class DocumentController {
	
	@GetMapping("Print/{type}")
	String printInvoice(@PathVariable String type){
		
		DocumentService ds = FactoryObject.createObject(type);
		ds.readData();
		ds.processData();
	return 	ds.printData();
		
		
		
	}

}
