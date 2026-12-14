package org.enset.democqrs.commands.controllers;


import org.axonframework.commandhandling.gateway.CommandGateway;
import org.enset.democqrs.commands.commands.AddAccountCommand;
import org.enset.democqrs.commands.dto.AddNewAccountRequestDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private CommandGateway commandGateway;

    public AccountCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }


    @PostMapping("")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO addNewAccountRequestDTO) {
        return commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                addNewAccountRequestDTO.initialBalance(),
                addNewAccountRequestDTO.currency())
        );
    }
}
