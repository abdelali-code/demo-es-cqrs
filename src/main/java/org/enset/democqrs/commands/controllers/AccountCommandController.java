package org.enset.democqrs.commands.controllers;


import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.enset.democqrs.commands.commands.AddAccountCommand;
import org.enset.democqrs.commands.dto.AddNewAccountRequestDTO;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }


    @PostMapping("")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO addNewAccountRequestDTO) {
        return commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                addNewAccountRequestDTO.initialBalance(),
                addNewAccountRequestDTO.currency())
        );
    }




    @GetMapping("/events/{accountId}")
    public Stream getEvent(@PathVariable("accountId") String  accountId) {
        return eventStore.readEvents(accountId).asStream();
    }
}
