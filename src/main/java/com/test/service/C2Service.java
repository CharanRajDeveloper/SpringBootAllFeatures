package com.test.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@Data
@AllArgsConstructor
public class C2Service {

	//private  C1Service c1Service;
	private final CommonService commonService;

	/*@Autowired
	public void setC1Service(C1Service c1Service) {
		this.c1Service = c1Service;
	}*/

	/*public C2Service(@Lazy C1Service c1Service) {
		this.c1Service = c1Service; //using constructors
	}*/
	
	

}
