package com.bank.route;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;

public class RestConfiguration extends RouteBuilder {
    
    @Override
    public void configure() throws Exception {
        
        restConfiguration()
            .component("platform-http")
            .bindingMode(RestBindingMode.json)
            .port(8080)
            .enableCORS(true);
        
        rest("/api/accounts")
            .post()
                .param().name("number").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .param().name("holder").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .param().name("balance").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .to("direct:createAccount")
            
            .put("/{accountNumber}")
                .param().name("holder").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .to("direct:updateAccount")
            
            .get()
                .to("direct:listAccounts")
            
            .post("/{accountNumber}/deposit")
                .param().name("amount").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .to("direct:deposit")
            
            .post("/{accountNumber}/withdraw")
                .param().name("amount").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .to("direct:withdraw")
            
            .post("/transfer")
                .param().name("from").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .param().name("to").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .param().name("amount").type(org.apache.camel.model.rest.RestParamType.query).required(true).endParam()
                .to("direct:transfer")
            
            .get("/transactions")
                .to("direct:listTransactions");
    }
}