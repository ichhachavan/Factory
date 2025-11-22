package com.example.demo.service;

public class WordDocumentService implements DocumentService {

	@Override
	public void readData() {
		System.out.println("read data from db");
		
	}

	@Override
	public void processData() {
		System.out.println("process data from db");
		
		
	}

	@Override
	public String printData() {
		System.out.println("print data");
		
		return null;
	}

}
