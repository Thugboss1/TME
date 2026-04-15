// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.mixin.client.gui;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.biome.Biome;
import net.minecraft.client.gui.GuiOverlayDebug;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiOverlayDebug.class })
public abstract class MixinGuiOverlayDebug
{
    @Redirect(method = { "call" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/biome/Biome;getBiomeName()Ljava/lang/String;"))
    public String colorizeBiomeName(final Biome biome) {
        return TextFormatting.AQUA + biome.func_185359_l();
    }
}
