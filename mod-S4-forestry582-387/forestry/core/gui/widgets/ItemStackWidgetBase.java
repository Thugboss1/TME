// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import forestry.core.utils.ItemTooltipUtil;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

public abstract class ItemStackWidgetBase extends Widget
{
    public ItemStackWidgetBase(final WidgetManager widgetManager, final int xPos, final int yPos) {
        super(widgetManager, xPos, yPos);
    }
    
    protected abstract ItemStack getItemStack();
    
    @Override
    public void draw(final int startX, final int startY) {
        final ItemStack itemStack = this.getItemStack();
        if (!itemStack.func_190926_b()) {
            RenderHelper.func_74520_c();
            GuiUtil.drawItemStack(this.manager.gui, itemStack, this.xPos + startX, this.yPos + startY);
            RenderHelper.func_74518_a();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ItemStack itemStack = this.getItemStack();
        final ToolTip tip = new ToolTip();
        if (!itemStack.func_190926_b()) {
            tip.add(ItemTooltipUtil.getInformation(itemStack));
        }
        return tip;
    }
}
