// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.mixin.minecraftforge.common;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraftforge.common.ForgeVersion;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = { ForgeVersion.class }, remap = false)
public class MixinForgeVersion
{
    @Inject(method = { "getVersion" }, at = { @At("HEAD") }, cancellable = true)
    private static void inject_at_head_getVersion(final CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(String.format("%d.%d.%d.%d", 14, 23, 5, 2855));
    }
}
