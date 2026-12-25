package com.cosmora.client;

import com.cosmora.Cosmora;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.event.InputEvent;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = Cosmora.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
class ClientKeyRegistration {
    static final KeyMapping OPEN_MENU = new KeyMapping(
            "key.cosmora.open_menu",
            GLFW.GLFW_KEY_K,
            "key.categories.cosmora"
    );

    @SubscribeEvent
    static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
    }
}

@Mod.EventBusSubscriber(modid = Cosmora.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {
    private static boolean auraEnabled = true;

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        Minecraft mc = Minecraft.getInstance();
        if (ClientKeyRegistration.OPEN_MENU.consumeClick() && mc.player != null) {
            mc.setScreen(new CosmeticScreen());
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || !auraEnabled) return;

        Player player = mc.player;
        if (player.tickCount % 4 == 0) {
            double angle = player.tickCount * 0.18;
            double radius = 0.65;
            double x = player.getX() + Math.cos(angle) * radius;
            double z = player.getZ() + Math.sin(angle) * radius;
            mc.level.addParticle(ParticleTypes.WITCH,
                    x, player.getY() + 0.15 + Math.sin(angle * 2) * 0.15, z,
                    0.0, 0.025, 0.0);
        }
    }

    public static void setAuraEnabled(boolean enabled) {
        auraEnabled = enabled;
    }

    public static boolean isAuraEnabled() {
        return auraEnabled;
    }
}
