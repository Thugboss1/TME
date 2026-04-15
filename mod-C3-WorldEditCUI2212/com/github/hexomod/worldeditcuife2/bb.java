// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.Validate;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;

public class bb extends aK
{
    private FontRenderer a;
    
    public bb(final List<String> lines) {
        this(lines, bb.b.field_71466_p);
    }
    
    public bb(final List<String> lines, final FontRenderer font) {
        super(lines);
        this.a(font);
    }
    
    public FontRenderer b() {
        return this.a;
    }
    
    public void a(final FontRenderer font) {
        Validate.notNull((Object)"Vanilla tooltip cannot have a null font");
        this.a = font;
        this.a_();
    }
    
    @Override
    protected void d_() {
        this.b(aj.a(this.a, this.a()), (this.a().size() == 1) ? 8 : (this.a().size() * 10));
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        GlStateManager.func_179097_i();
        if (!this.a().isEmpty()) {
            final int x = this.f();
            final int y = this.g();
            final int width = this.i();
            final int height = this.e();
            final int outlineColor = -267386864;
            func_73734_a(x - 3, y - 4, x + width + 3, y - 3, -267386864);
            func_73734_a(x - 3, y + height + 3, x + width + 3, y + height + 4, -267386864);
            func_73734_a(x - 3, y - 3, x + width + 3, y + height + 3, -267386864);
            func_73734_a(x - 4, y - 3, x - 3, y + height + 3, -267386864);
            func_73734_a(x + width + 3, y - 3, x + width + 4, y + height + 3, -267386864);
            final int gradient1 = 1347420415;
            final int gradient2 = (gradient1 & 0xFEFEFE) >> 1 | (gradient1 & 0xFF000000);
            this.func_73733_a(x - 3, y - 3 + 1, x - 3 + 1, y + height + 3 - 1, gradient1, gradient2);
            this.func_73733_a(x + width + 2, y - 3 + 1, x + width + 3, y + height + 3 - 1, gradient1, gradient2);
            this.func_73733_a(x - 3, y - 3, x + width + 3, y - 3 + 1, gradient1, gradient1);
            this.func_73733_a(x - 3, y + height + 2, x + width + 3, y + height + 3, gradient2, gradient2);
            for (int index = 0; index < this.a().size(); ++index) {
                this.a.func_175063_a((String)this.a().get(index), (float)x, (float)(y + index * 10), -1);
            }
        }
        GlStateManager.func_179126_j();
    }
}
