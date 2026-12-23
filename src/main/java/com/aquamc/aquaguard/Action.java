package com.aquamc.aquaguard;

/**
 * One client action inside a client tick, in packet order.
 * Attack actions can carry the target entity ID.
 */
public record Action(Type type, int slot, long at, int entityId) {

    /**
     * Backward-compatible constructor for existing checks.
     * -1 means no target entity is associated with this action.
     */
    public Action(Type type, int slot, long at) {
        this(type, slot, at, -1);
    }

    public enum Type {
        SWING,
        ATTACK,
        USE_ITEM,
        SLOT,
        RELEASE
    }

    public boolean hasTarget() {
        return type == Type.ATTACK && entityId >= 0;
    }
}
