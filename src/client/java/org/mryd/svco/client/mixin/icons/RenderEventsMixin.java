package org.mryd.svco.client.mixin.icons;

import com.mojang.blaze3d.vertex.PoseStack;
import de.maxhenkel.voicechat.voice.client.ClientPlayerStateManager;
import de.maxhenkel.voicechat.voice.client.RenderEvents;
import net.minecraft.network.chat.Component;
//? if >=1.21.9 {
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?}
//? if >=26.1 {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?} else if >=1.21.9 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
*///?}
//? if >=1.21.2 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
//?} else {
/*import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
*///?}
import org.mryd.svco.client.RelayIcons;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.UUID;

/**
 * Adds the relay icon as the last branch of SVC's nametag icon chain:
 * whispering, speaking, disconnected, other group, disabled — and then, when
 * none of those drew anything, "connected through the relay".
 *
 * <p>The hook is the chain's final {@code isPlayerDisabled} check, which SVC
 * only reaches after all of its own visibility checks passed (icons not
 * hidden, not the local player, GUI shown...). Targets are matched by name
 * only, because the descriptors change between versions; if a future SVC
 * reshapes the method the redirect just does not apply (optional config,
 * require 0) and the nametag goes without the icon.
 */
@Mixin(value = RenderEvents.class, remap = false)
public abstract class RenderEventsMixin {

    //? if >=1.21.9 {
    @Redirect(method = "onRenderName", at = @At(value = "INVOKE",
            target = "Lde/maxhenkel/voicechat/voice/client/ClientPlayerStateManager;isPlayerDisabled"))
    private boolean svco$relayIcon(ClientPlayerStateManager manager, UUID player,
                                   EntityRenderState state, CameraRenderState camera,
                                   PoseStack stack, SubmitNodeCollector collector) {
        boolean disabled = manager.isPlayerDisabled(player);
        // SVC only gets this far for avatars with a nametag
        if (!disabled && RelayIcons.isRelayPeer(player) && state instanceof AvatarRenderState avatar) {
            ((RenderEventsAccessor) (Object) this).svco$renderPlayerIcon(player, avatar.isDiscrete,
                    state.nameTag, RelayIcons.NAMETAG_ICON, stack, collector, avatar.lightCoords);
        }
        return disabled;
    }
    //?} else if >=1.21.2 {
    /*@Redirect(method = "onRenderName", at = @At(value = "INVOKE",
            target = "Lde/maxhenkel/voicechat/voice/client/ClientPlayerStateManager;isPlayerDisabled"))
    private boolean svco$relayIcon(ClientPlayerStateManager manager, UUID player,
                                   EntityRenderState state, Component name,
                                   PoseStack stack, MultiBufferSource buffers, int light) {
        boolean disabled = manager.isPlayerDisabled(player);
        if (!disabled && RelayIcons.isRelayPeer(player)) {
            ((RenderEventsAccessor) (Object) this).svco$renderPlayerIcon(player, state, name,
                    RelayIcons.NAMETAG_ICON, stack, buffers, light);
        }
        return disabled;
    }
    *///?} else if >=1.20.5 {
    /*@Redirect(method = "onRenderName", at = @At(value = "INVOKE",
            target = "Lde/maxhenkel/voicechat/voice/client/ClientPlayerStateManager;isPlayerDisabled"))
    private boolean svco$relayIcon(ClientPlayerStateManager manager, Player player,
                                   Entity entity, Component name, PoseStack stack,
                                   MultiBufferSource buffers, int light, float partialTicks) {
        boolean disabled = manager.isPlayerDisabled(player);
        if (!disabled && RelayIcons.isRelayPeer(player.getUUID())) {
            ((RenderEventsAccessor) (Object) this).svco$renderPlayerIcon(player, name,
                    RelayIcons.NAMETAG_ICON, stack, buffers, light, partialTicks);
        }
        return disabled;
    }
    *///?} else {
    /*@Redirect(method = "onRenderName", at = @At(value = "INVOKE",
            target = "Lde/maxhenkel/voicechat/voice/client/ClientPlayerStateManager;isPlayerDisabled"))
    private boolean svco$relayIcon(ClientPlayerStateManager manager, Player player,
                                   Entity entity, Component name, PoseStack stack,
                                   MultiBufferSource buffers, int light) {
        boolean disabled = manager.isPlayerDisabled(player);
        if (!disabled && RelayIcons.isRelayPeer(player.getUUID())) {
            ((RenderEventsAccessor) (Object) this).svco$renderPlayerIcon(player, name,
                    RelayIcons.NAMETAG_ICON, stack, buffers, light);
        }
        return disabled;
    }
    *///?}
}
