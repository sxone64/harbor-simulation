package com.github.sxone64.harbor.model.state.impl;

import com.github.sxone64.harbor.model.Tanker;
import java.io.Serial;

import com.github.sxone64.harbor.model.state.CustomsShip;
import org.jspecify.annotations.NullMarked;

/** A tanker in the service of the customs. */
@NullMarked
public final class CustomsTanker extends Tanker implements CustomsShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private boolean sirenOn;

    /**
     * Creates a customs tanker.
     *
     * @param details  the data common to every ship
     * @param volume   the volume in barrels
     */
    public CustomsTanker(Details details, int volume) {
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
