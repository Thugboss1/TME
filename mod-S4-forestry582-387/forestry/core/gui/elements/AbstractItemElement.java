// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.ItemTooltipUtil;
import java.util.List;
import net.minecraft.item.ItemStack;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;

public abstract class AbstractItemElement extends GuiElement
{
    public AbstractItemElement(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
    }
    
    public AbstractItemElement(final int xPos, final int yPos) {
        super(xPos, yPos, 16, 16);
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        final ItemStack itemStack = this.getStack();
        if (!itemStack.func_190926_b()) {
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GuiUtil.drawItemStack(Minecraft.func_71410_x().field_71466_p, itemStack, 0, 0);
            RenderHelper.func_74518_a();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        final ItemStack itemStack = this.getStack();
        return ItemTooltipUtil.getInformation(itemStack);
    }
    
    @Override
    public boolean hasTooltip() {
        return true;
    }
    
    protected abstract ItemStack getStack();
}
