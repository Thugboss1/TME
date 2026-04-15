// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.ResourceLocation;

public abstract class aY<V> extends aI<V>
{
    private static final ResourceLocation d;
    private static final int e = 8;
    
    public aY(final V minValue, final V maxValue, final ay.b<V> textFormatter, final V value) {
        super(minValue, maxValue, textFormatter, value);
        this.b(150, 20);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        super.d(viewport, lmx, lmy);
        GuiUtils.drawContinuousTexturedBox(aY.d, this.f(), this.g(), 0, 46, this.i(), this.e(), 200, 20, 2, 3, 2, 2, this.field_73735_i);
        final int handleCoord = this.a(this.d()) + (int)(this.q() * (this.b(this.d()) - 8));
        if (this.d() == E.X) {
            GuiUtils.drawContinuousTexturedBox(aY.d, handleCoord, this.g(), 0, 66, 8, this.e(), 200, 20, 2, 3, 2, 2, this.field_73735_i);
        }
        else {
            GuiUtils.drawContinuousTexturedBox(aY.d, this.f(), handleCoord, 0, 66, this.i(), 8, 200, 20, 2, 3, 2, 2, this.field_73735_i);
        }
        final String label = this.o().formatLabel(this);
        final int color = this.b(viewport, lmx, lmy) ? 16777120 : 16777215;
        if (this.d() == E.X) {
            this.func_73732_a(aY.b.field_71466_p, label, this.f() + this.i() / 2, this.g() + (this.e() - aY.b.field_71466_p.field_78288_b) / 2, color);
        }
        else {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(this.f() + (this.i() - aY.b.field_71466_p.field_78288_b) / 2), (float)(this.g() + this.e() / 2), 0.0f);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
            this.func_73732_a(aY.b.field_71466_p, label, 0, 0, color);
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        d = new ResourceLocation("textures/gui/widgets.png");
    }
}
