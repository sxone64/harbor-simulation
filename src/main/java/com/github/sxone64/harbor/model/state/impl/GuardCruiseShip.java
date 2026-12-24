package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.CruiseShip;
import java.io.Serial;
import java.nio.file.Path;

import com.github.sxone64.harbor.model.state.CoastGuardShip;
import org.jspecify.annotations.NullMarked;

/** A cruise ship in the service of the coast guard. */
@NullMarked
public final class GuardCruiseShip extends CruiseShip implements CoastGuardShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;
    private final String wantedListPath;

    /**
     * Creates a coast guard cruise ship.
     *
     * @param details        the data common to every ship
     * @param numPassengers  the number of passengers
     * @param wantedListPath the location of the wanted list file
     */
    public GuardCruiseShip(Details details, int numPassengers, Path wantedListPath) {
        super(details, numPassengers);
        this.wantedListPath = wantedListPath.toString();
    }

    @Override
    public boolean isSirenOn() {
        return sirenOn;
    }

    @Override
    public void setSirenOn(boolean on) {
        sirenOn = on;
    }

    @Override
    public Path getWantedListPath() {
        return Path.of(wantedListPath);
    }
}
