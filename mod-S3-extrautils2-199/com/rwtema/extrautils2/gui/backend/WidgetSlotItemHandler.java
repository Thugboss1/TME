// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.itemhandler.IItemHandlerUpdate;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class WidgetSlotItemHandler extends SlotItemHandler implements IWidget
{
    protected final int index;
    private IItemHandler itemHandler;
    private int x;
    private int y;
    private DynamicContainer container;
    
    public WidgetSlotItemHandler(final IItemHandler itemHandler, final int index, final int xPosition, final int yPosition) {
        super(itemHandler, index, xPosition + 1, yPosition + 1);
        this.itemHandler = itemHandler;
        this.index = index;
        this.x = xPosition;
        this.y = yPosition;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getW() {
        return 18;
    }
    
    public int getH() {
        return 18;
    }
    
    public void addToContainer(final DynamicContainer container) {
        (this.container = container).addSlot((Slot)this);
    }
    
    public void func_75220_a(final ItemStack p_75220_1_, final ItemStack p_75220_2_) {
        super.func_75220_a(p_75220_1_, p_75220_2_);
        this.container.onSlotChanged(this.field_75222_d);
        if (this.itemHandler instanceof IItemHandlerUpdate) {
            ((IItemHandlerUpdate)this.itemHandler).onChange(this.index);
        }
    }
    
    public void func_75218_e() {
        super.func_75218_e();
        this.container.onSlotChanged(this.field_75222_d);
        if (this.itemHandler instanceof IItemHandlerUpdate) {
            ((IItemHandlerUpdate)this.itemHandler).onChange(this.index);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
    }
    
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    public List<String> getToolTip() {
        return null;
    }
    
    public void addToGui(final DynamicGui gui) {
    }
}
