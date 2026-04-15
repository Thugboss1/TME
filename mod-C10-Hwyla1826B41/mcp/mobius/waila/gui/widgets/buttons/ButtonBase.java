// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets.buttons;

import mcp.mobius.waila.gui.interfaces.Signal;
import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.helpers.UIHelper;
import org.lwjgl.util.Point;
import java.util.Iterator;
import mcp.mobius.waila.gui.widgets.LabelFixedFont;
import net.minecraft.client.renderer.GlStateManager;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.util.ResourceLocation;
import mcp.mobius.waila.gui.widgets.WidgetBase;

public abstract class ButtonBase extends WidgetBase
{
    protected static ResourceLocation widgetsTexture;
    protected boolean mouseOver;
    
    public ButtonBase(final IWidget parent) {
        super(parent);
        this.mouseOver = false;
    }
    
    @Override
    public void draw() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final IWidget widget : this.widgets.values()) {
            if (widget instanceof LabelFixedFont) {
                if (this.mouseOver) {
                    ((LabelFixedFont)widget).setColor(16777120);
                }
                else {
                    ((LabelFixedFont)widget).setColor(16777215);
                }
            }
        }
        super.draw();
    }
    
    @Override
    public void draw(final Point pos) {
        this.saveGLState();
        int texOffset = 0;
        if (this.mouseOver) {
            texOffset = 1;
        }
        this.mc.func_110434_K().func_110577_a(ButtonBase.widgetsTexture);
        UIHelper.drawTexture(this.getPos().getX(), this.getPos().getY(), this.getSize().getX(), this.getSize().getY(), 0, 66 + texOffset * 20, 200, 20);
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
    
    @Override
    public IWidget getWidgetAtCoordinates(final double posX, final double posY) {
        return this;
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        if (event.button == 0) {
            this.emit(Signal.CLICKED, event.button);
        }
    }
    
    static {
        ButtonBase.widgetsTexture = new ResourceLocation("textures/gui/widgets.png");
    }
}
