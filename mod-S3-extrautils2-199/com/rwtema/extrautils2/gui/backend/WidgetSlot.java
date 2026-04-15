// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class WidgetSlot extends Slot implements IWidget
{
    boolean isISided;
    int side;
    private int x;
    private int y;
    
    public WidgetSlot(final IInventory inv, final int slot, final int x, final int y) {
        super(inv, slot, x + 1, y + 1);
        this.isISided = (inv instanceof ISidedInventory);
        this.x = x;
        this.y = y;
        this.side = 0;
        if (this.isISided) {
            this.side = 0;
            while (this.side < 6) {
                final int[] func_180463_a;
                final int[] slots = func_180463_a = ((ISidedInventory)inv).func_180463_a(EnumFacing.values()[this.side]);
                for (final int s : func_180463_a) {
                    if (s == slot) {
                        return;
                    }
                }
                ++this.side;
            }
        }
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return this.field_75224_c.func_94041_b(this.getSlotIndex(), par1ItemStack);
    }
    
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return true;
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
        container.addSlot(this);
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
