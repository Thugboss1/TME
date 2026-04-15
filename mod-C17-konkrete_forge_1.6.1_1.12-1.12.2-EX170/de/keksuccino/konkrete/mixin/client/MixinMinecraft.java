// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ Minecraft.class })
public class MixinMinecraft
{
    @Inject(at = { @At("RETURN") }, method = { "displayGuiScreen" })
    private void onDisplayGuiScreen(final GuiScreen screen, final CallbackInfo info) {
        if (screen != null) {
            Keyboard.enableRepeatEvents(true);
        }
        else {
            Keyboard.enableRepeatEvents(false);
        }
    }
}
