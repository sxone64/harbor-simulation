package com.github.sxone64.harbor.model;

import com.github.sxone64.harbor.model.state.impl.GuardContainerShip;
import java.io.Serial;
import org.jspecify.annotations.NullMarked;

/**
 * A ship that carries containers. Its capacity is measured in TEU
 * (twenty-foot equivalent unit), where one unit is the space taken by a
 * standard container 20 feet long.
 */
@NullMarked
public sealed class ContainerShip extends Ship
        permits GuardContainerShip {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int capacity;

    /**
     * Creates a container ship.
     *
     * @param details  the data common to every ship
     * @param capacity the capacity in TEU
     */
    public ContainerShip(Details details, int capacity) {
        super(details);
        this.capacity = capacity;
    }

    /** {@return the capacity in TEU} */
    public int getCapacity() {
        return capacity;
    }
}
