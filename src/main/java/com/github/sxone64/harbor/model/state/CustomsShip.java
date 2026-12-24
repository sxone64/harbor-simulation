package com.github.sxone64.harbor.model.state;

import com.github.sxone64.harbor.model.state.impl.CustomsCruiseShip;
import com.github.sxone64.harbor.model.state.impl.CustomsTanker;
import org.jspecify.annotations.NullMarked;

/** A ship of the customs service. */
@NullMarked
public sealed interface CustomsShip extends StateShip
        permits CustomsCruiseShip, CustomsTanker {

    @Override
    default Priority getPriority() {
        return Priority.LOW;
    }
}
