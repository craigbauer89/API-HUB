package com.mioestore.truelayer_test.Integration;

import com.mioestore.bank.client.api.DefaultApi;
import com.mioestore.bank.client.model.BankAccount;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;


@Service
public class HoldingsApiService {

	   public static Holdings getHoldings() {
	
		   return new Holdings();
	    }
}
