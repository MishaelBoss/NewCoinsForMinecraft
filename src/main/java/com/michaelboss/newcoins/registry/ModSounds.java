package com.michaelboss.newcoins.registry;

import com.michaelboss.newcoins.NewCoins;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, NewCoins.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> COINAGE_CRAFT =
            registerSoundEvent("block.coinage_block.craft");

    public static final DeferredHolder<SoundEvent, SoundEvent> COINAGE_FINISH =
            registerSoundEvent("block.coinage_block.finish");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(NewCoins.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
