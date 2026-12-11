package com.example.videoagreement;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;

public final class VideoAgreementClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) ->
                client.execute(() -> {
                    String worldKey = AgreementStore.getWorldKey(client);
                    if (!AgreementStore.hasAccepted(worldKey)) {
                        client.setScreen(new AgreementScreen(worldKey));
                    }
                })
        );
    }
}
