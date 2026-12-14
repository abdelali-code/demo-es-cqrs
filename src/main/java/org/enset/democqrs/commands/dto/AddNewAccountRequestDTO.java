package org.enset.democqrs.commands.dto;

public record AddNewAccountRequestDTO(double initialBalance, CurrencyType currency) {
}
