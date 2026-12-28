package com.allcrit.mixin;

import com.allcrit.AllCritSoundsClient;
import com.allcrit.CritConfig;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Todo sonido de golpe (ya sea el tuyo o el que manda el servidor de otros jugadores)
 * pasa por este método. Lo cambiamos por el sonido de golpe crítico.
 */
@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {

    @ModifyVariable(
            method = "playSound(Lnet/minecraft/entity/player/PlayerEntity;DDDLnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/sound/SoundCategory;FFJ)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private RegistryEntry<SoundEvent> allcrit$swapSound(RegistryEntry<SoundEvent> original) {
        CritConfig cfg = CritConfig.get();
        if (!cfg.enabled) return original;
        if (AllCritSoundsClient.REPLACED.contains(original.value())) {
            return RegistryEntry.of(SoundEvents.ENTITY_PLAYER_ATTACK_CRIT);
        }
        return original;
    }
}
