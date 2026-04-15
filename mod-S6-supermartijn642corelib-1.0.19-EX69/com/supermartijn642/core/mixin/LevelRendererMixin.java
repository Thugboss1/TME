// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.supermartijn642.core.render.RenderWorldEvent;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraftforge.client.ForgeHooksClient;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ForgeHooksClient.class })
public class LevelRendererMixin
{
    @Inject(method = { "dispatchRenderLast(Lnet/minecraft/client/renderer/RenderGlobal;F)V" }, at = { @At("HEAD") }, remap = false)
    private static void dispatchRenderLast(final RenderGlobal context, final float partialTicks, final CallbackInfo ci) {
        MinecraftForge.EVENT_BUS.post((Event)new RenderWorldEvent(partialTicks));
    }
}
