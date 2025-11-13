package com.jobPortal.job_portal.Config;




import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class MailConfig {

    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        // Set Gmail SMTP server details
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);

        // Set your Gmail account credentials
        mailSender.setUsername("your_email@gmail.com");  // replace with your Gmail
        mailSender.setPassword("your_app_password");     // replace with your App Password

        // Additional mail properties
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");  // enable for debugging

        return mailSender;
    }
}
