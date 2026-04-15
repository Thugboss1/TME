// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import org.lwjgl.util.Point;
import java.util.Iterator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import mcp.mobius.waila.gui.interfaces.IWidget;

public class LayoutCropping extends LayoutBase
{
    int xOffset;
    int yOffset;
    
    public LayoutCropping(final IWidget parent) {
        super(parent);
        this.xOffset = 0;
        this.yOffset = 0;
    }
    
    public void setOffsets(final int xoffset, final int yoffset) {
        this.xOffset = xoffset;
        this.yOffset = yoffset;
    }
    
    @Override
    public void draw() {
        this.rez = new ScaledResolution(this.mc);
        this.saveGLState();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
        this.draw(this.getPos());
        GL11.glEnable(3089);
        GL11.glScissor(this.getPos().getX() * this.rez.func_78325_e(), (this.rez.func_78328_b() - (this.getPos().getY() + this.getSize().getY())) * this.rez.func_78325_e(), this.getSize().getX() * this.rez.func_78325_e(), this.getSize().getY() * this.rez.func_78325_e());
        GlStateManager.func_179109_b((float)this.xOffset, (float)this.yOffset, 0.0f);
        for (final IWidget widget : this.renderQueue_LOW.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        for (final IWidget widget : this.renderQueue_MEDIUM.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        for (final IWidget widget : this.renderQueue_HIGH.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        GL11.glDisable(3089);
        this.loadGLState();
    }
    
    @Override
    public void draw(final Point pos) {
        super.draw(pos);
    }
}
