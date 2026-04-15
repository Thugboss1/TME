// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets.movable;

import mcp.mobius.waila.gui.helpers.UIHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.Signal;
import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.util.ResourceLocation;
import mcp.mobius.waila.gui.widgets.WidgetBase;

public class PictureMovableRC extends WidgetBase
{
    protected ResourceLocation texture;
    private double offsetX;
    private double offsetY;
    
    public PictureMovableRC(final IWidget parent, final String uri) {
        super(parent);
        this.texture = new ResourceLocation(uri);
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        this.offsetX = event.x - this.geom.getUnalignedPos(this.parent).getX();
        this.offsetY = event.y - this.geom.getUnalignedPos(this.parent).getY();
    }
    
    @Override
    public void onMouseDrag(final MouseEvent event) {
        double newX = event.x - this.offsetX;
        double newY = event.y - this.offsetY;
        newX = Math.max(newX, this.parent.getLeft());
        newY = Math.max(newY, this.parent.getTop());
        newX = Math.min(newX, this.parent.getRight());
        newY = Math.min(newY, this.parent.getBottom());
        this.setPos((newX - this.parent.getLeft()) / this.parent.getSize().getX() * 100.0, (newY - this.parent.getTop()) / this.parent.getSize().getY() * 100.0);
        this.emit(Signal.DRAGGED, this.getPos());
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
