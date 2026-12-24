package com.github.sxone64.harbor.model;

import java.io.Serial;
import org.jspecify.annotations.NullMarked;

/**
 * A ship that carries liquid cargo. Its volume is measured in barrels, the
 * standard unit for oil, where one barrel is 42 US gallons (about 159
 * liters).
 */
@NullMarked
public non-sealed class Tanker extends Ship {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int volume;

    /**
     * Creates a tanker.
     *
     * @param details the data common to every ship
     * @param volume  the volume in barrels
     */
    public Tanker(Details details, int volume) {
        super(details);
        this.volume = volume;
    }

    /** {@return the volume in barrels} */
    public int getVolume() {
        return volume;
    }
}
