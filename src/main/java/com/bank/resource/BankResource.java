package com.bank.resource;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import com.bank.service.BankService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.math.BigDecimal;
import java.util.List;

@Path("/api/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BankResource {
    
    @Inject
    BankService service;
    
    @POST
    public Response createAccount(@QueryParam("number") String number, 
                                   @QueryParam("holder") String holder,
                                   @QueryParam("balance") BigDecimal balance) {
        try {
            Account account = service.createAccount(number, holder, balance);
            return Response.ok(account).build();
        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
    
    @PUT
    @Path("/{accountNumber}")
    public Response updateAccount(@PathParam("accountNumber") String accountNumber,
                                   @QueryParam("holder") String holder) {
        try {
            Account account = service.updateAccount(accountNumber, holder);
            return Response.ok(account).build();
        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
    
    @POST
    @Path("/{accountNumber}/deposit")
    public Response deposit(@PathParam("accountNumber") String accountNumber,
                            @QueryParam("amount") BigDecimal amount) {
        try {
            Account account = service.deposit(accountNumber, amount);
            return Response.ok(account).build();
        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
    
    @POST
    @Path("/{accountNumber}/withdraw")
    public Response withdraw(@PathParam("accountNumber") String accountNumber,
                             @QueryParam("amount") BigDecimal amount) {
        try {
            Account account = service.withdraw(accountNumber, amount);
            return Response.ok(account).build();
        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
    
    @POST
    @Path("/transfer")
    public Response transfer(@QueryParam("from") String from,
                             @QueryParam("to") String to,
                             @QueryParam("amount") BigDecimal amount) {
        try {
            service.transfer(from, to, amount);
            return Response.ok("Transfer completed successfully").build();
        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }
    
    @GET
    public List<Account> listAll() {
        return Account.listAll();
    }
    
    @GET
    @Path("/transactions")
    public List<Transaction> listTransactions() {
        return Transaction.listAll();
    }
}