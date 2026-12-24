package com.github.sxone64.harbor.model.state;

import java.nio.file.Path;

import com.github.sxone64.harbor.model.state.impl.GuardContainerShip;
import com.github.sxone64.harbor.model.state.impl.GuardCruiseShip;
import com.github.sxone64.harbor.model.state.impl.GuardTanker;
import org.jspecify.annotations.NullMarked;

/** A ship of the coast guard. */
@NullMarked
public sealed interface CoastGuardShip extends StateShip
        permits GuardContainerShip, GuardCruiseShip, GuardTanker {

    @Override
    default Priority getPriority() {
        return Priority.MEDIUM;
    }

    /** {@return the location of the wanted list file} */
    Path getWantedListPath();
}
