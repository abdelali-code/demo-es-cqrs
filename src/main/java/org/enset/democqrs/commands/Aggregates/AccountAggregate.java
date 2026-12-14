package org.enset.democqrs.commands.Aggregates;


import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.enset.democqrs.commands.commands.AddAccountCommand;
import org.enset.democqrs.enums.AccountStatus;
import org.enset.democqrs.events.AccountCreatedEvent;

@Aggregate
@NoArgsConstructor
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;


    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        log.info("command handler {}", command.getId());
        if (command.getSoldeInitial() <= 0) throw new IllegalArgumentException("balace insuffisent");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getSoldeInitial(),
                AccountStatus.CREATED,
                command.getCurrency())
        );
    }


    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        log.info("command event sourcing handler {}", event.getAccountId());
        this.accountId = event.getAccountId();
        this.balance = event.getBalanceInitial();
        this.status = event.getStatus();
    }
}
