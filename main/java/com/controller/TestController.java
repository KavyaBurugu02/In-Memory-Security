package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	@GetMapping("/hi")
	public String hi()
	{
		return "Hiii!";
	}
	@GetMapping("/bye")
	public String bye()
	{
		return "Byeee!";
	}
	@GetMapping("/open")
	public String open()
	{
		return "Open to all!";
	}
	@GetMapping("/noAccess")
	public String noAccess()
	{
		return "Access Denied!";
	}

}
