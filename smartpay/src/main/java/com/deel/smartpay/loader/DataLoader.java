package com.deel.smartpay.loader;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.deel.smartpay.entity.Transaction;
import com.deel.smartpay.entity.User;
import com.deel.smartpay.repository.TransactionRepository;
import com.deel.smartpay.repository.UserRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepo;
    private final TransactionRepository txnRepo;

    public DataLoader(UserRepository u, TransactionRepository t) {
        this.userRepo = u;
        this.txnRepo = t;
    }

    @Override
    public void run(String... args) throws Exception {

        BufferedReader userReader = new BufferedReader(
                new InputStreamReader(new ClassPathResource("data/users.csv").getInputStream()));

        userReader.lines().skip(1).forEach(l -> {
            try {
                String[] a = l.split(",", 2);

                User user = new User();   // ❗ DO NOT SET ID

                String[] name = a[1].trim().split(" ", 2);
                user.setFirstName(name[0]);
                user.setLastName(name.length > 1 ? name[1] : "");

                userRepo.save(user);
            } catch (Exception e) {
                System.out.println("Skipping bad user row: " + l);
            }
        });

        BufferedReader txnReader = new BufferedReader(
                new InputStreamReader(new ClassPathResource("data/transactions.csv").getInputStream()));

        txnReader.lines().skip(1).forEach(l -> {
            try {
                String[] a = l.split(",", 3);

                Transaction tx = new Transaction();   // ❗ DO NOT SET ID
                tx.setDescription(a[2].replace("\"", "").trim());

                txnRepo.save(tx);
            } catch (Exception e) {
                System.out.println("Skipping bad txn row: " + l);
            }
        });
    }
}
