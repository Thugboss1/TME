// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.ServerListEntryNormal;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ServerListEntryNormal.class })
public class MixinOnlineServerEntry
{
    @Inject(at = { @At("HEAD") }, method = { "drawTextureAt" }, cancellable = true)
    private void onDrawIcon(final int p_99891_, final int p_99892_, final ResourceLocation p_99893_, final CallbackInfo info) {
        if (!(boolean)FancyMenu.config.getOrDefault("show_server_icons", (Object)true)) {
            info.cancel();
        }
    }
    
    @Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;drawRect(IIIII)V"), method = { "drawEntry" })
    private void onFillInRender(final int i, final int j, final int left, final int top, final int right) {
        if (FancyMenu.config.getOrDefault("show_server_icons", (Object)true)) {
            Gui.func_73734_a(i, j, left, top, right);
        }
    }
}
