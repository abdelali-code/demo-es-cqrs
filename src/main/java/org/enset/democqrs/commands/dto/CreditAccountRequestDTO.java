package org.enset.democqrs.commands.dto;

import org.enset.democqrs.enums.CurrencyType;

public record CreditAccountRequestDTO(String accountId, double amount, CurrencyType currency) {
}
