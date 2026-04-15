// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class br<T>
{
    protected boolean a;
    protected boolean b;
    protected boolean c;
    protected bF d;
    
    public br() {
        this.a = true;
        this.b = true;
        this.c = false;
        this.d = bF.Hidden;
    }
    
    public boolean a() {
        return this.a;
    }
    
    public T a(final boolean blend) {
        this.a = blend;
        return (T)this;
    }
    
    public boolean b() {
        return this.b;
    }
    
    public T b(final boolean transparency) {
        this.b = transparency;
        return (T)this;
    }
    
    public boolean c() {
        return this.c;
    }
    
    public T c(final boolean hidden) {
        this.c = hidden;
        return (T)this;
    }
    
    protected abstract void a(final bI p0);
    
    public static void a(final br renderer) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179090_x();
        GlStateManager.func_179106_n();
        if (renderer.a) {
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        }
        else {
            GlStateManager.func_179084_k();
        }
        if (renderer.b) {
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.0f);
        }
        if (renderer.c) {
            GlStateManager.func_179126_j();
            GlStateManager.func_179132_a(false);
        }
    }
    
    public static void b(final br renderer) {
        if (renderer.c) {
            GlStateManager.func_179132_a(true);
        }
        if (renderer.b) {
            GlStateManager.func_179118_c();
            GlStateManager.func_179092_a(519, 0.0f);
        }
        if (renderer.a) {
            GlStateManager.func_179084_k();
        }
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179121_F();
    }
    
    public static boolean a(final br renderer, final bs overlayColor) {
        if (!renderer.c) {
            return false;
        }
        if (overlayColor.c() == null) {
            return false;
        }
        overlayColor.c().g();
        GlStateManager.func_179143_c(518);
        overlayColor.c().h();
        return true;
    }
    
    public static boolean b(final br renderer, final bs overlayColor) {
        if (overlayColor.b() == null) {
            return false;
        }
        if (overlayColor.b().b() == null) {
            return false;
        }
        overlayColor.b().g();
        if (renderer.c) {
            GlStateManager.func_179143_c(513);
        }
        else {
            GlStateManager.func_179143_c(515);
        }
        overlayColor.b().h();
        return true;
    }
}
