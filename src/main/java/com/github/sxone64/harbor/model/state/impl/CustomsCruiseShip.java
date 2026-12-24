package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.CruiseShip;
import java.io.Serial;

import com.github.sxone64.harbor.model.state.CustomsShip;
import org.jspecify.annotations.NullMarked;

/** A cruise ship in the service of the customs. */
@NullMarked
public final class CustomsCruiseShip extends CruiseShip implements CustomsShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;

    /**
     * Creates a customs cruise ship.
     *
     * @param details       the data common to every ship
     * @param numPassengers the number of passengers
     */
    public CustomsCruiseShip(Details details, int numPassengers) {
        super(details, numPassengers);
    }

    @Override
    public boolean isSirenOn() {
        return sirenOn;
    }

    @Override
    public void setSirenOn(boolean on) {
        sirenOn = on;
    }
}
