// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import net.minecraft.item.ItemStack;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlItemDisplay extends Control implements ITooltip
{
    private boolean hasTooltip;
    private ItemStack itemStack;
    private boolean rotating;
    
    public ControlItemDisplay(final IWidget parent, final int x, final int y) {
        this(parent, x, y, 16);
    }
    
    public ControlItemDisplay(final IWidget parent, final int f, final int y, final ItemStack stack, final boolean tooltip) {
        this(parent, f, y, 16);
        this.setItemStack(stack);
        if (tooltip) {
            this.setTooltip();
        }
    }
    
    public ControlItemDisplay(final IWidget parent, final int x, final int y, final int size) {
        super(parent, x, y, size, size);
        this.itemStack = ItemStack.field_190927_a;
        this.hasTooltip = false;
        this.rotating = false;
    }
    
    public void setTooltip() {
        this.hasTooltip = true;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        if (this.itemStack.func_190926_b()) {
            return;
        }
        final IPoint relativeToWindow = this.getAbsolutePosition().sub(this.getTopParent().getPosition());
        if (relativeToWindow.xPos() > Window.get(this).getSize().xPos() + 100 || relativeToWindow.yPos() > Window.get(this).getSize().yPos() + 100) {
            return;
        }
        GlStateManager.func_179126_j();
        if (this.getSize().xPos() != 16) {
            GlStateManager.func_179094_E();
            final float scale = this.getSize().xPos() / 16.0f;
            GlStateManager.func_179152_a(scale, scale, 1.0f);
            RenderUtil.drawItem(Point.ZERO, this.itemStack, this.rotating);
            GlStateManager.func_179121_F();
        }
        else {
            RenderUtil.drawItem(Point.ZERO, this.itemStack, this.rotating);
        }
        GlStateManager.func_179141_d();
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.getItemStack();
    }
    
    @Override
    public boolean showBasicHelpTooltipsByDefault() {
        return this.getItemStack().func_190926_b();
    }
    
    public void setItemStack(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.hasTooltip && !this.itemStack.func_190926_b()) {
            final List<String> itemStackTooltip = this.itemStack.func_82840_a(((Window)this.getTopParent()).getPlayer(), tooltipFlag);
            tooltip.add(itemStackTooltip);
            tooltip.setItemStack(this.itemStack);
        }
        super.getTooltip(tooltip, tooltipFlag);
    }
    
    public void setRotating() {
        this.rotating = true;
    }
    
    public void setHasTooltip(final boolean hasTooltip) {
        this.hasTooltip = hasTooltip;
    }
}
