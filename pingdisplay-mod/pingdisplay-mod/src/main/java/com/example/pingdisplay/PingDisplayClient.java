package com.example.pingdisplay;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public class PingDisplayClient implements ClientModInitializer {

    // Farbe "hellblau" für das Wort "Ping:" (ARGB ohne Alpha, also 0xRRGGBB)
    private static final int FARBE_HELLBLAU = 0x55FFFF;
    // Farbe für den Zahlenwert (Standard weiß)
    private static final int FARBE_WEISS = 0xFFFFFF;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            // Wenn kein Spieler oder keine Server-Verbindung vorhanden ist, nichts anzeigen
            if (client.player == null || client.getNetworkHandler() == null) {
                return;
            }

            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            if (entry == null) {
                return;
            }

            int ping = entry.getLatency();

            String label = "Ping: ";
            String value = ping + " ms";

            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();

            // Breite des kompletten Textes berechnen, um ihn mittig über der Hotbar zu zentrieren
            int labelWidth = client.textRenderer.getWidth(label);
            int valueWidth = client.textRenderer.getWidth(value);
            int totalWidth = labelWidth + valueWidth;

            int x = (screenWidth - totalWidth) / 2;
            // Hotbar liegt am unteren Bildschirmrand, Text wird etwas darüber platziert
            int y = screenHeight - 35;

            // "Ping:" in Hellblau zeichnen
            drawContext.drawText(client.textRenderer, label, x, y, FARBE_HELLBLAU, true);
            // den Zahlenwert direkt danach in Weiß zeichnen
            drawContext.drawText(client.textRenderer, value, x + labelWidth, y, FARBE_WEISS, true);
        });
    }
}
