package com.deel.smartpay.service;

import java.util.*;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import org.springframework.stereotype.Service;

import com.deel.smartpay.entity.Transaction;
import com.deel.smartpay.entity.User;
import com.deel.smartpay.repository.TransactionRepository;
import com.deel.smartpay.repository.UserRepository;

@Service
public class UserMatchingService {

    private final UserRepository userRepo;
    private final TransactionRepository txnRepo;
    private final JaroWinklerSimilarity similarity = new JaroWinklerSimilarity();

    public UserMatchingService(UserRepository u, TransactionRepository t){
        this.userRepo = u;
        this.txnRepo = t;
    }

//    public List<Map<String,Object>> matchUsers(String txnId){
//
//        Long id = Long.parseLong(txnId);   // 🔥 FIX HERE
//
//        Transaction tx = txnRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Transaction not found"));
//
//        String text = tx.getDescription().toLowerCase();
//
//        List<Map<String,Object>> result = new ArrayList<>();
//
//        for(User u : userRepo.findAll()){
//            String fullName = (u.getFirstName() + " " + u.getLastName()).toLowerCase();
//            double score = similarity.apply(text, fullName);
//
//            if(score > 0.75){
//                Map<String,Object> m = new HashMap<>();
//                m.put("id", u.getId());
//                m.put("match_metric", score);
//                result.add(m);
//            }
//        }
//
//        result.sort((a,b) ->
//            Double.compare((double)b.get("match_metric"),
//                           (double)a.get("match_metric"))
//        );
//
//        return result;
//    }
    public List<Map<String,Object>> matchUsers(String txnId){

        Long id = Long.parseLong(txnId);
        Transaction tx = txnRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        String desc = tx.getDescription().toLowerCase();

        List<Map<String,Object>> result = new ArrayList<>();

        for(User u : userRepo.findAll()){
            String fullName = (u.getFirstName()+" "+u.getLastName()).toLowerCase();

            double bestScore = 0;

            for(String word : desc.split(" ")){
                double s = similarity.apply(word, fullName);
                bestScore = Math.max(bestScore, s);
            }

            if(bestScore > 0.80){
                Map<String,Object> m = new HashMap<>();
                m.put("id", u.getId());
                m.put("match_metric", bestScore);
                result.add(m);
            }
        }

        result.sort((a,b) ->
            Double.compare((double)b.get("match_metric"),
                           (double)a.get("match_metric")));

        return result;
    }

}
