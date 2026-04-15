// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.fancymenu.mainwindow.MainWindowHandler;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.client.gui.ScaledResolution;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ScaledResolution.class })
public class MixinScaledResolution
{
    @Shadow
    @Mutable
    @Final
    private double field_78332_c;
    @Shadow
    @Mutable
    @Final
    private double field_78329_d;
    @Shadow
    private int field_78333_a;
    @Shadow
    private int field_78331_b;
    @Shadow
    private int field_78330_e;
    
    @Inject(at = { @At("TAIL") }, method = { "<init>" })
    protected void onNewInstanceTail(final Minecraft mc, final CallbackInfo info) {
        if (MainWindowHandler.isGuiScaleSet()) {
            this.field_78333_a = mc.field_71443_c;
            this.field_78331_b = mc.field_71440_d;
            this.field_78330_e = 1;
            final boolean flag = mc.func_152349_b();
            int i = MainWindowHandler.getGuiScale();
            if (i == 0) {
                i = 1000;
            }
            while (this.field_78330_e < i && this.field_78333_a / (this.field_78330_e + 1) >= 320 && this.field_78331_b / (this.field_78330_e + 1) >= 240) {
                ++this.field_78330_e;
            }
            if (flag && this.field_78330_e % 2 != 0 && this.field_78330_e != 1) {
                --this.field_78330_e;
            }
            this.field_78332_c = this.field_78333_a / (double)this.field_78330_e;
            this.field_78329_d = this.field_78331_b / (double)this.field_78330_e;
            this.field_78333_a = MathHelper.func_76143_f(this.field_78332_c);
            this.field_78331_b = MathHelper.func_76143_f(this.field_78329_d);
        }
    }
}
