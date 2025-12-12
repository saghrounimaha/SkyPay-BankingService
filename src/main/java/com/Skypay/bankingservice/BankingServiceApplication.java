package com.Skypay.bankingservice;

import com.Skypay.bankingservice.models.Account;
import com.Skypay.bankingservice.models.Transaction;
import com.Skypay.bankingservice.services.AccountService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingServiceApplication.class, args);

        Account account = new Account();

         account.deposit(1000, "10-01-2012");
         account.deposit(2000, "13-01-2012");
         account.withdraw(500, "14-01-2012");

        account.printStatement();
    }

}
