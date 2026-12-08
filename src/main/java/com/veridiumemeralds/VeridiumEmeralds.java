package com.veridiumemeralds;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@Mod(VeridiumEmeralds.MOD_ID)
public final class VeridiumEmeralds {
    public static final String MOD_ID = "veridiumemeralds";

    private static final ResourceLocation OVERRIDE_PACK =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "datapacks/veridiumemeralds");

    public VeridiumEmeralds(IEventBus modEventBus) {
        modEventBus.addListener(this::addPackFinders);
    }

    private void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) {
            return;
        }

        event.addPackFinders(
                OVERRIDE_PACK,
                PackType.SERVER_DATA,
                Component.literal("Veridium Emeralds"),
                PackSource.BUILT_IN,
                true,
                Pack.Position.TOP
        );
    }
}
