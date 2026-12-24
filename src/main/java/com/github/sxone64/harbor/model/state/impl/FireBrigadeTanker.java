package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.Tanker;
import java.io.Serial;

import com.github.sxone64.harbor.model.state.FireBrigadeShip;
import org.jspecify.annotations.NullMarked;

/** A tanker in the service of the fire brigade. */
@NullMarked
public final class FireBrigadeTanker extends Tanker implements FireBrigadeShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;

    /**
     * Creates a fire brigade tanker.
     *
     * @param details  the data common to every ship
     * @param volume   the volume in barrels
     */
    public FireBrigadeTanker(Details details, int volume) {
        super(details, volume);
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
