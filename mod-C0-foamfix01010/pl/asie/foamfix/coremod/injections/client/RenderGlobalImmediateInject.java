// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections.client;

import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;

public class RenderGlobalImmediateInject extends RenderGlobal
{
    public RenderGlobalImmediateInject(final Minecraft mcIn) {
        super(mcIn);
    }
    
    public void func_174959_b(final BlockPos blockpos) {
        final int i = blockpos.func_177958_n();
        final int j = blockpos.func_177956_o();
        final int k = blockpos.func_177952_p();
        this.func_184385_a(i - 1, j - 1, k - 1, i + 1, j + 1, k + 1, false);
    }
}
