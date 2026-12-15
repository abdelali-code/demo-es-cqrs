package org.enset.democqrs.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.enset.democqrs.enums.AccountStatus;
import org.enset.democqrs.enums.CurrencyType;

@Getter
@AllArgsConstructor
public class AccountCreditedEvent {
    private String accountId;
    private double amount;
    private CurrencyType currency;
}
