// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.fx;

import net.minecraft.profiler.Profiler;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;

public final class ParticleRenderDispatcher
{
    public static int wispFxCount;
    public static int depthIgnoringWispFxCount;
    public static int sparkleFxCount;
    public static int fakeSparkleFxCount;
    public static int lightningCount;
    
    public static void dispatch() {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final Profiler profiler = Minecraft.func_71410_x().field_71424_I;
        GL11.glPushAttrib(64);
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179092_a(516, 0.003921569f);
        GlStateManager.func_179140_f();
        profiler.func_76320_a("sparkle");
        FXSparkle.dispatchQueuedRenders(tessellator);
        profiler.func_76318_c("wisp");
        FXWisp.dispatchQueuedRenders(tessellator);
        profiler.func_76319_b();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GL11.glPopAttrib();
    }
    
    static {
        ParticleRenderDispatcher.wispFxCount = 0;
        ParticleRenderDispatcher.depthIgnoringWispFxCount = 0;
        ParticleRenderDispatcher.sparkleFxCount = 0;
        ParticleRenderDispatcher.fakeSparkleFxCount = 0;
        ParticleRenderDispatcher.lightningCount = 0;
    }
}
