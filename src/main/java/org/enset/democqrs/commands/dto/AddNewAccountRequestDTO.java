package org.enset.democqrs.commands.dto;

import org.enset.democqrs.enums.CurrencyType;

public record AddNewAccountRequestDTO(double initialBalance, CurrencyType currency) {
}
