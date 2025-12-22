package com.alpha.DemoRideWave.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {


    @Autowired
    private JavaMailSender javaMailSender;

	public void seeMail(String tomail, String subject, String message) {
		// TODO Auto-generated method stub
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setTo(tomail);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setFrom("ajaykumarrr504@gmail.com");
		simpleMailMessage.setText(message);
		javaMailSender.send(simpleMailMessage);

	}

}
