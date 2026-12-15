package org.enset.democqrs.commands.Aggregates;


import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.enset.democqrs.commands.commands.AddAccountCommand;
import org.enset.democqrs.commands.commands.CreditAccountCommand;
import org.enset.democqrs.enums.AccountStatus;
import org.enset.democqrs.events.AccountCreatedEvent;
import org.enset.democqrs.events.AccountCreditedEvent;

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


    @CommandHandler
    public AccountAggregate(CreditAccountCommand command) {
        log.info("command credit handler {} balance {}", command.getId(), this.balance);
        //if (command.getAmount() > this.balance) throw new IllegalArgumentException("balace insuffisent");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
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


    @EventSourcingHandler
    public void on(AccountCreditedEvent event) {
        log.info("command credited event sourcing handler {} current balance {}",
                event.getAccountId(), this.balance);
        this.accountId = event.getAccountId();
        this.balance -= event.getAmount();
    }
}
