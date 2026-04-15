// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.helpers.UIHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.util.ResourceLocation;

public class PictureSwitch extends WidgetBase
{
    private ResourceLocation texture1;
    private ResourceLocation texture2;
    private boolean mouseOver;
    
    public PictureSwitch(final IWidget parent, final String uri1, final String uri2) {
        super(parent);
        this.mouseOver = false;
        this.texture1 = new ResourceLocation(uri1);
        this.texture2 = new ResourceLocation(uri2);
    }
    
    @Override
    public void draw(final Point pos) {
        this.saveGLState();
        final ResourceLocation texture = this.mouseOver ? this.texture2 : this.texture1;
        GlStateManager.func_179094_E();
        this.texManager.func_110577_a(texture);
        UIHelper.drawTexture(pos.getX(), pos.getY(), this.getSize().getX(), this.getSize().getY());
        GlStateManager.func_179121_F();
        this.loadGLState();
    }
    
    @Override
    public void onMouseEnter(final MouseEvent event) {
        this.mouseOver = true;
    }
    
    @Override
    public void onMouseLeave(final MouseEvent event) {
        this.mouseOver = false;
    }
}
