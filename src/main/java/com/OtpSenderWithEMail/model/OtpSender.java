package com.OtpSenderWithEMail.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OtpSender {

private String email;

private String subject;
private String password;

private String otp;





}
