package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.ContainerShip;
import java.io.Serial;
import java.nio.file.Path;

import com.github.sxone64.harbor.model.state.CoastGuardShip;
import org.jspecify.annotations.NullMarked;

/** A container ship in the service of the coast guard. */
@NullMarked
public final class GuardContainerShip extends ContainerShip implements CoastGuardShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;
    private final String wantedListPath;

    /**
     * Creates a coast guard container ship.
     *
     * @param details        the data common to every ship
     * @param capacity       the capacity in TEU
     * @param wantedListPath the location of the wanted list file
     */
    public GuardContainerShip(Details details, int capacity, Path wantedListPath) {
        super(details, capacity);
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
