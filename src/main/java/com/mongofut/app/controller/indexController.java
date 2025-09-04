package com.mongofut.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mongofut.app.entity.Asociacion;
import com.mongofut.app.repository.AsociacionRepository;




@Controller

public class indexController {

 
	@GetMapping({"/", "/index", "/inicio", "/volver"})
	public String redirectToHomepage() {
		
		return  "index.html";
		
	}

	

	@GetMapping({"/men", "/menu"})
	public String VolverMenu() {
		return "lista.html";
	}
	

	
}
