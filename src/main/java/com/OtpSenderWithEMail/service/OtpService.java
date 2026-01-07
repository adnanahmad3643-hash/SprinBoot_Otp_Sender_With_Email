package com.OtpSenderWithEMail.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.OtpSenderWithEMail.model.OtpSender;
@Service
public class OtpService {

	@Autowired
	private JavaMailSender sender;

	public String genrateOtp() {
		return String.valueOf(1000 + new Random().nextInt(9000));

	}

	public OtpSender otpModel(OtpSender otps) {
		String otp = genrateOtp();
		otps.setOtp(otp);
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(otps.getEmail());
		message.setSubject(otps.getSubject());
		message.setText(otps.getPassword() + "\n YOUR OTP IS :" + otp);
		System.out.println(otp);
		sender.send(message);

		return otps;
	}
}
