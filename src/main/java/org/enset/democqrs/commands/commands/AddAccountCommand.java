package org.enset.democqrs.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.enset.democqrs.enums.CurrencyType;


@Getter
@AllArgsConstructor
public class AddAccountCommand {

    @TargetAggregateIdentifier
    private String id;
    private double soldeInitial;
    private CurrencyType currency;
}
