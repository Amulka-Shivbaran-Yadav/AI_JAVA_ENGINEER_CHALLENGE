package com.deel.smartpay.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.deel.smartpay.entity.Transaction;
import com.deel.smartpay.repository.TransactionRepository;

@Service
public class SemanticSearchService {
	
	 private final TransactionRepository txnRepo;

	    public SemanticSearchService(TransactionRepository t){
	        this.txnRepo = t;
	    }

	    private double[] embed(String s){
	        double[] v = new double[10];
	        for(int i=0;i<s.length() && i<10;i++){
	            v[i] = s.charAt(i);
	        }
	        return v;
	    }

	    private double similarity(double[] a,double[] b){
	        double sum=0;
	        for(int i=0;i<a.length;i++){
	            sum+=Math.abs(a[i]-b[i]);
	        }
	        return 1/(1+sum);
	    }

	    public Map<String,Object> search(String text){

	        double[] in = embed(text);
	        int tokens = text.split("\\s+").length;

	        List<Map<String,Object>> list = new ArrayList<>();

	        for(Transaction tx : txnRepo.findAll()){
	            double score = similarity(in, embed(tx.getDescription()));
	            list.add(Map.of("id",tx.getId(),"embedding_score",score));
	        }

	        list.sort((a,b) ->
	            Double.compare((double)b.get("embedding_score"),(double)a.get("embedding_score"))
	        );

	        return Map.of("transactions",list,"total_number_of_tokens_used",tokens);
	    }

}
