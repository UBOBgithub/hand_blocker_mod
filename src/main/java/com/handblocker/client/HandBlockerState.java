package com.handblocker.client;

public final class HandBlockerState {
    private static boolean locked = false;

    private HandBlockerState() {
    }

    public static boolean isLocked() {
        return locked;
    }

    public static void toggle() {
        locked = !locked;
    }

    public static void setLocked(boolean locked) {
        HandBlockerState.locked = locked;
    }
}
