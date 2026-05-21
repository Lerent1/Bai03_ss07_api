package org.example.bai03_ss07.service;

import org.example.bai03_ss07.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class BankingService {
    private double balance = 50000000;

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        if (amount <= 0) {
            return "Số tiền rút phải lớn hơn 0";
        }

        if (amount > balance) {
            return "Rút tiền thất bại: Số dư không đủ";
        }

        balance -= amount;
        return "Rút tiền thành công. Số dư còn lại: " + balance + " VND";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {

        if (amount <= 0) {
            return "Số tiền chuyển phải lớn hơn 0";
        }

        if (amount > balance) {
            return "Chuyển khoản thất bại: Số dư không đủ";
        }

        balance -= amount;

        return "Chuyển khoản thành công đến "
                + toUser
                + ". Số dư còn lại: "
                + balance
                + " VND";
    }

    public String getBalance() {
        return "Số dư hiện tại: " + balance + " VND";
    }
}