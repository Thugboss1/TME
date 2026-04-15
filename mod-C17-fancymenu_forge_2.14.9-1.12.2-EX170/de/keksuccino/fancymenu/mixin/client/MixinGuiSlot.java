// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.events.RenderGuiListBackgroundEvent;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.gui.GuiSlot;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiSlot.class })
public abstract class MixinGuiSlot
{
    @Inject(at = { @At("HEAD") }, method = { "drawContainerBackground" }, cancellable = false, remap = false)
    private void onRenderListBackgroundPre(final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        final RenderGuiListBackgroundEvent.Pre e = new RenderGuiListBackgroundEvent.Pre((GuiSlot)this);
        MinecraftForge.EVENT_BUS.post((Event)e);
    }
    
    @Inject(at = { @At("TAIL") }, method = { "drawContainerBackground" }, cancellable = false, remap = false)
    private void onRenderListBackgroundPost(final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        final RenderGuiListBackgroundEvent.Post e = new RenderGuiListBackgroundEvent.Post((GuiSlot)this);
        MinecraftForge.EVENT_BUS.post((Event)e);
    }
}
