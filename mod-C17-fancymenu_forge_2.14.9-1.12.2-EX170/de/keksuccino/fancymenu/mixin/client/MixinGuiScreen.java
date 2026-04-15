// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.events.GuiInitCompletedEvent;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiScreen.class })
public class MixinGuiScreen
{
    @Inject(at = { @At("TAIL") }, method = { "setWorldAndResolution" }, cancellable = false)
    private void onInitCompleted(final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        final GuiInitCompletedEvent e = new GuiInitCompletedEvent((GuiScreen)this);
        MinecraftForge.EVENT_BUS.post((Event)e);
    }
}
