package org.example.bai03_ss07.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai03_ss07.service.BankingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
@RequiredArgsConstructor
public class BankingController {
    private final BankingService bankingService;

    @PostMapping("/withdraw")
    public String withdraw(
            @RequestParam double amount,
            @RequestParam String otp
    ) {
        return bankingService.withdraw(amount, otp);
    }

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam String toUser,
            @RequestParam double amount,
            @RequestParam String otp
    ) {
        return bankingService.transfer(toUser, amount, otp);
    }

    @GetMapping("/balance")
    public String getBalance() {
        return bankingService.getBalance();
    }
}