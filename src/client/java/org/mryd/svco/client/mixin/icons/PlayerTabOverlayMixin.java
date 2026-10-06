package org.mryd.svco.client.mixin.icons;

import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.mryd.svco.client.RelayIcons;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.UUID;

/**
 * Appends the relay glyph to relay users' names in the player list. The list
 * sizes its columns from this same name, so the glyph never overlaps the ping.
 */
@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {

    @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
    private void svco$markRelayUsers(PlayerInfo info, CallbackInfoReturnable<Component> cir) {
        //? if >=1.21.9 {
        UUID player = info.getProfile().id();
        //?} else {
        /*UUID player = info.getProfile().getId();
        *///?}
        if (RelayIcons.showInPlayerList(player)) {
            cir.setReturnValue(RelayIcons.decorate(cir.getReturnValue()));
        }
    }
}
