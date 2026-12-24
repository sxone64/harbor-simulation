package com.github.sxone64.harbor.model;

import java.io.Serial;
import java.io.Serializable;
import java.nio.file.Path;
import java.util.Optional;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/** A ship and the data that identifies it. */
@NullMarked
public abstract sealed class Ship implements Serializable
        permits ContainerShip, CruiseShip, Tanker {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String name;
    private final String imo;
    private final String engineNum;
    private final @Nullable String photo;
    private final String registrationNum;
    private final int speed;

    /**
     * Creates a ship.
     *
     * @param details the data common to every ship
     */
    protected Ship(Details details) {
        name = details.name();
        imo = details.imo();
        engineNum = details.engineNum();
        var path = details.photo();
        photo = path == null ? null : path.toString();
        registrationNum = details.registrationNum();
        speed = details.speed();
    }

    /** {@return the name of the ship} */
    public String getName() {
        return name;
    }

    /** {@return the IMO number} */
    public String getImo() {
        return imo;
    }

    /** {@return the engine number} */
    public String getEngineNum() {
        return engineNum;
    }

    /** {@return the location of the photo, if the ship has one} */
    public Optional<Path> getPhoto() {
        return Optional.ofNullable(photo)
                .map(Path::of);
    }

    /** {@return the registration number} */
    public String getRegistrationNum() {
        return registrationNum;
    }

    /** {@return the speed of the ship} */
    public int getSpeed() {
        return speed;
    }

    /**
     * The data common to every ship, as given when a ship is created.
     *
     * @param name            the name of the ship
     * @param imo             the IMO number
     * @param engineNum       the engine number
     * @param photo           the location of the photo, or {@code null} if
     *                        the ship has none
     * @param registrationNum the registration number
     * @param speed           the speed of the ship
     */
    public record Details(String name, String imo, String engineNum,
            @Nullable Path photo, String registrationNum, int speed) {
    }
}
