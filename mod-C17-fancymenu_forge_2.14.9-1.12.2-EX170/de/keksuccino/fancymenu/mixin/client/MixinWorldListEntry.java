// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.client.gui.Gui;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.client.gui.GuiListWorldSelectionEntry;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiListWorldSelectionEntry.class })
public class MixinWorldListEntry
{
    @Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;drawModalRectWithCustomSizedTexture(IIFFIIFF)V"), method = { "drawEntry" })
    private void onBlitInRender(final int x, final int y, final float u, final float v, final int width, final int height, final float textureWidth, final float textureHeight) {
        if (textureHeight == 32.0f) {
            if (FancyMenu.config.getOrDefault("show_world_icons", (Object)true)) {
                Gui.func_146110_a(x, y, u, v, width, height, textureWidth, textureHeight);
            }
        }
        else {
            Gui.func_146110_a(x, y, u, v, width, height, textureWidth, textureHeight);
        }
    }
    
    @Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;drawRect(IIIII)V"), method = { "drawEntry" })
    private void onFillInRender(final int p_93174_, final int p_93175_, final int p_93176_, final int p_93177_, final int p_93178_) {
        if (FancyMenu.config.getOrDefault("show_world_icons", (Object)true)) {
            Gui.func_73734_a(p_93174_, p_93175_, p_93176_, p_93177_, p_93178_);
        }
    }
}
