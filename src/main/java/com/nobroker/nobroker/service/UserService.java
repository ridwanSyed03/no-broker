package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.LoginRequestDto;
import com.nobroker.nobroker.entity.Otp;
import com.nobroker.nobroker.entity.User;
import com.nobroker.nobroker.repository.OtpRepository;
import com.nobroker.nobroker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    public UserService(UserRepository userRepository, OtpRepository otpRepository) {
        this.userRepository = userRepository;
        this.otpRepository = otpRepository;
    }

    public Optional<User> findByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }

    public void save(User newUser) {
        userRepository.save(newUser);
    }

    public boolean isUserPresent(String phone) {
       return userRepository.findByPhone(phone).isPresent();
    }

    public void insertOtp(String phone, String code){
        Otp otp  = new Otp();
        otp.setMobile(phone);
        otp.setCode(code);
        otpRepository.save(otp);

    }

    public boolean authenticateUser(LoginRequestDto loginRequest) {
        Optional<Otp> otp = otpRepository.findActiveOtpByMobile("+91"+loginRequest.getPhoneNumber());
        if(otp.isEmpty()){
            return false;
        }
        if(otp.get().getCode().equals(loginRequest.getOtp())){
            otpRepository.delete(otp.get());
            return true;
        }
        otpRepository.delete(otp.get());
        return false;
    }
}
