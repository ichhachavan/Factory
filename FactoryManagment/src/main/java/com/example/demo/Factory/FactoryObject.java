package com.example.demo.Factory;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelDocumentService;
import com.example.demo.service.PdfDocumentService;
import com.example.demo.service.WordDocumentService;

public class FactoryObject  {
		
		
	public static	DocumentService	createObject(String type)
		{
			if (type.equals("pdf")) {
				DocumentService ds = new PdfDocumentService();
			    return ds;
			
			}

			if (type.equals("excel")) {
				DocumentService ds = new ExcelDocumentService();
			   return ds;
			
			}
			
			if (type.equals("word")) {
				DocumentService ds = new WordDocumentService();
				 return ds;

			}
			
			return null;
			
			
			
			
			
		}
		
		
		
	}


