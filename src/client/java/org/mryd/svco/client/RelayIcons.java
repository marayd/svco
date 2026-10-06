package org.mryd.svco.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
//? if >=1.21.9
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
//? if >=1.21.11 {
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.resources.ResourceLocation;
*///?}

import java.util.UUID;

/**
 * Marks players who are connected through the relay, so it is obvious who can
 * hear you: an icon next to their nametag and a glyph after their name in the
 * player list.
 *
 * <p>The nametag icon is drawn by SVC's own nametag renderer, as one more
 * branch of its icon chain (see {@code RenderEventsMixin}): speaking players
 * keep SVC's speaker icon, idle relay users get this one. The player list
 * glyph is a bitmap font character ({@code assets/svco/font/relay.json}).
 *
 * <p>The marks are drawn locally from the room's peer list, so the setting
 * only hides them on this client; everyone else still sees our mark if they
 * have it on. Render-thread only, like the peer list it reads.
 */
public final class RelayIcons {

    /**
     * {@code assets/svco/textures/icons/relay.png}. Up to 1.20.6 SVC binds
     * nametag icons as plain textures; from 1.21.1 it looks them up in the GUI
     * atlas, where its {@code icons/} directory source picks this file up too.
     */
    //? if >=1.21.11 {
    public static final Identifier NAMETAG_ICON = Identifier.fromNamespaceAndPath("svco", "icons/relay");
    private static final Identifier FONT = Identifier.fromNamespaceAndPath("svco", "relay");
    //?} else if >=1.21.1 {
    /*public static final ResourceLocation NAMETAG_ICON = ResourceLocation.fromNamespaceAndPath("svco", "icons/relay");
    private static final ResourceLocation FONT = ResourceLocation.fromNamespaceAndPath("svco", "relay");
    *///?} else {
    /*public static final ResourceLocation NAMETAG_ICON = new ResourceLocation("svco", "textures/icons/relay.png");
    private static final ResourceLocation FONT = new ResourceLocation("svco", "relay");
    *///?}

    private static final Component TAB_SUFFIX = Component.literal(" ").append(
            Component.literal("\uE000").withStyle(Style.EMPTY
                    //? if >=1.21.9 {
                    .withFont(new FontDescription.Resource(FONT))
                    //?} else {
                    /*.withFont(FONT)
                    *///?}
                    // the glyph is tinted by the text colour; keep it white under team colours
                    .withColor(ChatFormatting.WHITE)
                    .withBold(false)
                    .withItalic(false)));

    private RelayIcons() {
    }

    /** Another player in the current relay room, with the marks enabled. */
    public static boolean isRelayPeer(UUID player) {
        VoiceSession session = activeSession();
        return session != null && session.hasPeer(player);
    }

    /** Player list: the room's peers, and ourselves while connected through the relay. */
    public static boolean showInPlayerList(UUID player) {
        VoiceSession session = activeSession();
        if (session == null) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.player.getUUID().equals(player)) {
            return true;
        }
        return session.hasPeer(player);
    }

    /** {@code name} followed by the relay glyph. */
    public static Component decorate(Component name) {
        return name.copy().append(TAB_SUFFIX);
    }

    private static VoiceSession activeSession() {
        if (!SvcoConfig.get().relayIcons) {
            return null;
        }
        FallbackManager manager = FallbackManager.instance();
        if (manager == null || manager.status() != FallbackManager.Status.CONNECTED) {
            return null;
        }
        return manager.session();
    }
}
