package com.gamingroom;

/**
 * Base class for all game-related entities.
 * Holds common id and name attributes.
 */
public abstract class Entity {

    protected long id;
    protected String name;

    public Entity(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Entity [id=" + id + ", name=" + name + "]";
    }
}