package com.OtpSenderWithEMail.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.OtpSenderWithEMail.model.OtpSender;
import com.OtpSenderWithEMail.service.OtpService;
@RestController
public class MyController {

	@Autowired
	private OtpService service;
	
	
	@PostMapping("/mysaver")
	public OtpSender saveData(@RequestBody OtpSender sender)
	{
	 return service.otpModel(sender);
	}

}
