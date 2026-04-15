// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.multiplayer.WorldClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.profiler.Profiler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ Minecraft.class })
public abstract class MixinMinecraft
{
    @Shadow
    @Final
    public Profiler field_71424_I;
    @Shadow
    public WorldClient field_71441_e;
    
    @Inject(method = { "runTick" }, at = { @At(value = "CONSTANT", args = { "stringValue=levelRenderer" }, shift = At.Shift.BY, by = -3) })
    private void onRunTick(final CallbackInfo ci) {
        this.field_71424_I.func_76318_c("lighting");
        ((ILightingEngineProvider)this.field_71441_e).getLightingEngine().processLightUpdates();
    }
}
