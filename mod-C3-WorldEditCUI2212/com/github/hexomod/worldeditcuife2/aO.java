// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;

public class aO extends aD implements P
{
    private static final int a = 3;
    private static final int d = 10;
    private static final ResourceLocation e;
    private static final ResourceLocation f;
    private final aP g;
    
    protected static void b(final int left, final int top, final int right, final int bottom) {
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder buf = tes.func_178180_c();
        aO.b.func_110434_K().func_110577_a(aO.f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final double u = Math.ceil((right - left) / 8.0) / 2.0;
        final double v = Math.ceil((bottom - top) / 8.0) / 2.0;
        buf.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0, v).func_181675_d();
        buf.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(u, v).func_181675_d();
        buf.func_181662_b((double)right, (double)top, 0.0).func_187315_a(u, 0.0).func_181675_d();
        buf.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        tes.func_78381_a();
    }
    
    public aO() {
        this.g = new aP(this);
        this.b(20, 20);
    }
    
    @Override
    public void a() {
        super.a();
        this.g.a();
    }
    
    @Override
    protected void a(final J viewport) {
        final int maxX = viewport.a(viewport.a().a() - 10 - this.g.i());
        this.g.a(MathHelper.func_76125_a(this.f(), 0, maxX));
        final int maxY = viewport.c(viewport.a().b() - 10 - this.g.e());
        this.g.b(MathHelper.func_76125_a(this.g(), 0, maxY));
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        final int u = 0;
        final int v = 46 + ((hover || this.c_()) ? 40 : 20);
        GuiUtils.drawContinuousTexturedBox(aO.e, this.f(), this.g(), u, v, this.i(), this.e(), 200, 20, 2, 3, 2, 2, this.field_73735_i);
        b(this.f() + 3, this.g() + 3, this.j() - 3, this.k() - 3);
        func_73734_a(this.f() + 3, this.g() + 3, this.j() - 3, this.k() - 3, this.p());
    }
    
    @Override
    public List<K> q() {
        return (List<K>)(this.c_() ? ImmutableList.of((Object)this.g) : ImmutableList.of());
    }
    
    @Override
    public J a(final J viewport, final K child) {
        if (child == this.g) {
            return viewport.e();
        }
        throw new P.a(this, child);
    }
    
    static {
        e = new ResourceLocation("textures/gui/widgets.png");
        f = new ResourceLocation("guilib", "textures/gui/checkerboard_tile.png");
    }
}
