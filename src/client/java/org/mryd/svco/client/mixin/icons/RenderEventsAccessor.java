package org.mryd.svco.client.mixin.icons;

import com.mojang.blaze3d.vertex.PoseStack;
import de.maxhenkel.voicechat.voice.client.RenderEvents;
import net.minecraft.network.chat.Component;
//? if >=1.21.9 {
import net.minecraft.client.renderer.SubmitNodeCollector;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?}
//? if >=1.21.2 <1.21.9
/*import net.minecraft.client.renderer.entity.state.EntityRenderState;*/
//? if <1.21.2
/*import net.minecraft.world.entity.player.Player;*/
//? if >=1.21.11 {
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.resources.ResourceLocation;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.UUID;

/**
 * SVC's private nametag icon renderer: draws a sprite to the right of the
 * nametag, see-through and sneak-aware, at the right place for the running
 * Minecraft version.
 */
@Mixin(value = RenderEvents.class, remap = false)
public interface RenderEventsAccessor {

    //? if >=1.21.11 {
    @Invoker("renderPlayerIcon")
    void svco$renderPlayerIcon(UUID player, boolean discrete, Component name, Identifier texture,
                               PoseStack stack, SubmitNodeCollector collector, int light);
    //?} else if >=1.21.9 {
    /*@Invoker("renderPlayerIcon")
    void svco$renderPlayerIcon(UUID player, boolean discrete, Component name, ResourceLocation texture,
                               PoseStack stack, SubmitNodeCollector collector, int light);
    *///?} else if >=1.21.2 {
    /*@Invoker("renderPlayerIcon")
    void svco$renderPlayerIcon(UUID player, EntityRenderState state, Component name, ResourceLocation texture,
                               PoseStack stack, MultiBufferSource buffers, int light);
    *///?} else if >=1.20.5 {
    /*@Invoker("renderPlayerIcon")
    void svco$renderPlayerIcon(Player player, Component name, ResourceLocation texture,
                               PoseStack stack, MultiBufferSource buffers, int light, float partialTicks);
    *///?} else {
    /*@Invoker("renderPlayerIcon")
    void svco$renderPlayerIcon(Player player, Component name, ResourceLocation texture,
                               PoseStack stack, MultiBufferSource buffers, int light);
    *///?}
}
