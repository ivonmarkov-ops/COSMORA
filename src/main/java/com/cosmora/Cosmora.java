package com.cosmora;

import com.cosmora.network.CosmoraNetwork;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Cosmora.MOD_ID)
public class Cosmora {
    public static final String MOD_ID = "cosmora";

    public Cosmora() {
        CosmoraNetwork.register();
    }
}
