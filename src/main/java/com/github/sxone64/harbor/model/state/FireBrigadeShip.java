package com.github.sxone64.harbor.model.state;

import com.github.sxone64.harbor.model.state.impl.FireBrigadeTanker;
import org.jspecify.annotations.NullMarked;

/** A ship of the fire brigade. */
@NullMarked
public sealed interface FireBrigadeShip extends StateShip
        permits FireBrigadeTanker {

    @Override
    default Priority getPriority() {
        return Priority.HIGH;
    }
}
