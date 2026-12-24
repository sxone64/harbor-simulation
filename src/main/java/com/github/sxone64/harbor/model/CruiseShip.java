package com.github.sxone64.harbor.model;

import java.io.Serial;
import org.jspecify.annotations.NullMarked;

/** A ship that carries passengers. */
@NullMarked
public non-sealed class CruiseShip extends Ship {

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
