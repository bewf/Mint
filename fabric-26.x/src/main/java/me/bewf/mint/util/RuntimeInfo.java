package me.bewf.mint.util;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;

import java.util.Optional;

public final class RuntimeInfo {

    private RuntimeInfo() {
    }

    public static final String PREFIX_AQUA = ChatFormatting.AQUA.toString();
    public static final String GRAY = ChatFormatting.GRAY.toString();
    public static final String DARK_GRAY = ChatFormatting.DARK_GRAY.toString();
    public static final String GOLD = ChatFormatting.GOLD.toString();
    public static final String GREEN = ChatFormatting.GREEN.toString();
    public static final String RED = ChatFormatting.RED.toString();

    public static String currentMinecraftVersion() {
        Optional<net.fabricmc.loader.api.ModContainer> minecraft = FabricLoader.getInstance().getModContainer("minecraft");
        if (minecraft.isPresent()) {
            return minecraft.get().getMetadata().getVersion().getFriendlyString();
        }

        return "unknown";
    }

    public static void sendChatMessage(String legacyFormattedText) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        if (chat(Component.literal(legacyFormattedText))) return;

        System.out.println(legacyFormattedText);
    }

    public static boolean chat(Component message) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return false;

        try {
            //? if >= 26.1 {
            client.player.sendSystemMessage(message);
            //?} else {
            /*client.player.displayClientMessage(message, false);
            *///?}
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    public static boolean command(String command) {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection == null) return false;

        try {
            connection.sendCommand(command);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }
}
