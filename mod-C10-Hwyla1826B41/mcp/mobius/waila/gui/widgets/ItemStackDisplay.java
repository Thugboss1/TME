// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.overlay.DisplayUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.item.ItemStack;

public class ItemStackDisplay extends WidgetBase
{
    ItemStack stack;
    
    public ItemStackDisplay(final IWidget parent) {
        this(parent, null);
    }
    
    public ItemStackDisplay(final IWidget parent, final ItemStack stack) {
        super(parent);
        this.stack = ItemStack.field_190927_a;
        this.stack = stack;
        this.setSize(16.0, 16.0);
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    public void setStack(final ItemStack stack) {
        this.stack = stack;
    }
    
    @Override
    public void draw(final Point pos) {
        if (this.stack.func_190926_b()) {
            return;
        }
        final float scaleX = this.getSize().getX() / 16.0f;
        final float scaleY = this.getSize().getY() / 16.0f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(scaleX, scaleY, 1.0f);
        RenderHelper.func_74520_c();
        DisplayUtil.renderStack((int)(pos.getX() / scaleX), (int)(pos.getY() / scaleX), this.stack);
        GlStateManager.func_179121_F();
    }
}
