// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.helpers.UIHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.util.ResourceLocation;

public class PictureDisplay extends WidgetBase
{
    protected ResourceLocation texture;
    
    public PictureDisplay(final IWidget parent, final String uri) {
        super(parent);
        this.texture = new ResourceLocation(uri);
    }
    
    @Override
    public void draw(final Point pos) {
        this.saveGLState();
        GlStateManager.func_179094_E();
        this.texManager.func_110577_a(this.texture);
        UIHelper.drawTexture(pos.getX(), pos.getY(), this.getSize().getX(), this.getSize().getY());
        GlStateManager.func_179121_F();
        this.loadGLState();
    }
}
