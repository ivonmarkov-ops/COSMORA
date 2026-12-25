package com.cosmora.network;

/**
 * Network registration point.
 *
 * The first prototype keeps cosmetic preview client-side. In the next stage,
 * register SimpleChannel packets here to sync selected cosmetics from the
 * server to every tracking client (required for multiplayer visibility).
 */
public final class CosmoraNetwork {
    private CosmoraNetwork() {}

    public static void register() {
        // SimpleChannel + packet registration will be added in the multiplayer stage.
    }
}
