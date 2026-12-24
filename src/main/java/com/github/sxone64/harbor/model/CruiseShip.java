package com.github.sxone64.harbor.model;

import com.github.sxone64.harbor.model.state.impl.CustomsCruiseShip;
import com.github.sxone64.harbor.model.state.impl.GuardCruiseShip;
import java.io.Serial;
import org.jspecify.annotations.NullMarked;

/** A ship that carries passengers. */
@NullMarked
public sealed class CruiseShip extends Ship
        permits GuardCruiseShip, CustomsCruiseShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int numPassengers;

    /**
     * Creates a cruise ship.
     *
     * @param details       the data common to every ship
     * @param numPassengers the number of passengers
     */
    public CruiseShip(Details details, int numPassengers) {
        super(details);
        this.numPassengers = numPassengers;
    }

    /** {@return the number of passengers} */
    public int getNumPassengers() {
        return numPassengers;
    }
}
