package com.allcrit;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

import java.util.Set;

public class AllCritSoundsClient implements ClientModInitializer {
    /** Sonidos de golpe vanilla que se reemplazan por el crítico. */
    public static final Set<SoundEvent> REPLACED = Set.of(
            SoundEvents.ENTITY_PLAYER_ATTACK_STRONG,
            SoundEvents.ENTITY_PLAYER_ATTACK_WEAK,
            SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK,
            SoundEvents.ENTITY_PLAYER_ATTACK_NODAMAGE,
            SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP
    );

    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        CritConfig.load();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.allcritsounds.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "key.categories.allcritsounds"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                CritConfig cfg = CritConfig.get();
                cfg.enabled = !cfg.enabled;
                CritConfig.save();
                if (cfg.toggleMessage && client.player != null) {
                    client.player.sendMessage(Text.literal("Crit sounds: " + (cfg.enabled ? "ON" : "OFF")), true);
                }
            }
        });

        // Partículas de crítico en tus propios golpes (solo visual, no cambia el daño real).
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            CritConfig cfg = CritConfig.get();
            if (world.isClient && cfg.enabled && cfg.critParticles
                    && entity instanceof LivingEntity && !player.isSpectator()) {
                player.addCritParticles(entity);
            }
            return ActionResult.PASS;
        });
    }
}
