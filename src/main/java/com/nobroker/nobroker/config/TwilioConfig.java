package com.nobroker.nobroker.config;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class TwilioConfig {

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.auth-token}")
    private String authToken;

    @Value("${twilio.from-phone}")
    private String fromPhone;

    public String sendOtp(String toPhone) {
        Twilio.init(accountSid, authToken);

        String otp = generateOtp();

//        Message.creator(
//                new com.twilio.type.PhoneNumber(toPhone),
//                new com.twilio.type.PhoneNumber(fromPhone),
//                "Your NoBroker OTP is: " + otp
//        ).create();

        return otp;
    }

    private String generateOtp() {
        Random random = new Random();
        int otpInt = 100000 + random.nextInt(900000);
        return String.valueOf(otpInt);
    }
}