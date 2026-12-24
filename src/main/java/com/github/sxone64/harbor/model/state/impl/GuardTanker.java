package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.Tanker;
import java.io.Serial;
import java.nio.file.Path;

import com.github.sxone64.harbor.model.state.CoastGuardShip;
import org.jspecify.annotations.NullMarked;

/** A tanker in the service of the coast guard. */
@NullMarked
public final class GuardTanker extends Tanker implements CoastGuardShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;
    private final String wantedListPath;

    /**
     * Creates a coast guard tanker.
     *
     * @param details        the data common to every ship
     * @param volume         the volume in barrels
     * @param wantedListPath the location of the wanted list file
     */
    public GuardTanker(Details details, int volume, Path wantedListPath) {
        super(details, volume);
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
