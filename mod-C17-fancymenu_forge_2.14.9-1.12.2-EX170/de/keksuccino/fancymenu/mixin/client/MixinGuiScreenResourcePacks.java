// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiScreenResourcePacks.class })
public class MixinGuiScreenResourcePacks
{
    @Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;refreshResources()V"), method = { "actionPerformed" })
    protected void onActionPerformed(final Minecraft minecraft) {
        minecraft.func_110436_a();
        System.out.println("[FANCYMENU] Updating animation sizes..");
        AnimationHandler.setupAnimationSizes();
    }
}
