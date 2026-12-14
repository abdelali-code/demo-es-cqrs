package org.enset.democqrs.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.enset.democqrs.enums.AccountStatus;
import org.enset.democqrs.enums.CurrencyType;

@Getter
@AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double balanceInitial;
    private AccountStatus status;
    private CurrencyType currency;
}
