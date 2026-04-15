// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.util.ResourceLocation;

public class aN extends aC implements R
{
    public static final int a = 10;
    private static final ResourceLocation d;
    private aA e;
    
    public aN(final String label) {
        this(label, false);
    }
    
    public aN(final String label, final boolean checked) {
        super(label, checked);
    }
    
    public void a(final aA tooltip) {
        this.e = tooltip;
    }
    
    @Override
    protected void d_() {
        int width = 10;
        if (!StringUtils.isBlank((CharSequence)this.b())) {
            width += 2 + aN.b.field_71466_p.func_78256_a(this.b());
        }
        this.b(width, 10);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        aN.b.field_71446_o.func_110577_a(aN.d);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.f(), this.g(), 0, this.c() ? 10 : 0, 10, 10);
        if (!StringUtils.isBlank((CharSequence)this.b())) {
            aN.b.field_71466_p.func_175063_a(this.b(), (float)(this.f() + 10 + 2), (float)(this.g() + 1), this.b(viewport, lmx, lmy) ? 16777120 : 16777215);
        }
    }
    
    @Override
    public K c(final int hoveredMillis) {
        return this.e;
    }
    
    static {
        d = new ResourceLocation("guilib", "textures/gui/checkbox.png");
    }
}
