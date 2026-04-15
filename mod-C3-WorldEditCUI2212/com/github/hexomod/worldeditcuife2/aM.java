// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.client.config.GuiUtils;
import org.apache.commons.lang3.Validate;
import net.minecraft.util.ResourceLocation;

public class aM extends aB implements ao
{
    private static final ResourceLocation a;
    private String d;
    
    public aM(final String label, final am.a handler) {
        super(handler);
        this.b(200, 20);
        this.d = label;
    }
    
    @Override
    public String c() {
        return this.d;
    }
    
    public aM b(final String label) {
        Validate.notNull((Object)label, "Vanilla button label cannot be null", new Object[0]);
        this.d = label;
        return this;
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        final int u = 0;
        final int v = 46 + this.c(hover);
        GuiUtils.drawContinuousTexturedBox(aM.a, this.f(), this.g(), u, v, this.i(), this.e(), 200, 20, 2, 3, 2, 2, this.field_73735_i);
        final String actualLabel = aj.a(aM.b.field_71466_p, this.d, this.i() - 6);
        this.func_73732_a(aM.b.field_71466_p, actualLabel, this.f() + this.i() / 2, this.g() + (this.e() - aM.b.field_71466_p.field_78288_b) / 2, this.d(hover));
    }
    
    private int c(final boolean hover) {
        return this.b() ? (hover ? 40 : 20) : 0;
    }
    
    private int d(final boolean hover) {
        return this.b() ? (hover ? 16777120 : 14737632) : 6250336;
    }
    
    static {
        a = new ResourceLocation("textures/gui/widgets.png");
    }
}
