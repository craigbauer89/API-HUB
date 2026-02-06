package com.mioestore.truelayer_test.Integration;

import com.mioestore.bank.client.model.BankAccount;

import java.util.Map;

import org.apache.camel.ProducerTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HoldingsIntegrationController {


    private final HoldingsApiService bankApiService;

    public HoldingsIntegrationController(HoldingsApiService bankApiService) {
       this.bankApiService = bankApiService;
   }

   @GetMapping("/integration/account") // no accountId needed
   public static Holdings getHoldings() {
        return HoldingsApiService.getHoldings();
    }


}
