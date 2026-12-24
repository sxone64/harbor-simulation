package com.github.sxone64.harbor.model.state;

import org.jspecify.annotations.NullMarked;

/**
 * A ship in the service of the state. It has a siren, and while the siren is
 * on the ship has priority over other ships according to its {@link Priority}.
 */
@NullMarked
public sealed interface StateShip
        permits CoastGuardShip, CustomsShip, FireBrigadeShip {

    /** Priority of a state service, declared from lowest to highest. */
    enum Priority {
        LOW, MEDIUM, HIGH
    }

    /** {@return the priority of the service this ship belongs to} */
    Priority getPriority();

    /** {@return whether the siren is on} */
    boolean isSirenOn();

    /**
     * Turns the siren on or off.
     *
     * @param on whether the siren should be on
     */
    void setSirenOn(boolean on);
}
