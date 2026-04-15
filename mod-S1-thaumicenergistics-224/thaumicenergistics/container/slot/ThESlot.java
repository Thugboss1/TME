// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class ThESlot extends Slot
{
    private static IInventory EMPTY;
    private IItemHandler itemHandler;
    private int x;
    private int y;
    private boolean affectedBySlotCount;
    
    public ThESlot(final IItemHandler handler, final int index, final int xPosition, final int yPosition) {
        this(handler, index, xPosition, yPosition, true);
    }
    
    public ThESlot(final IItemHandler handler, final int index, final int xPosition, final int yPosition, final boolean affectedBySlotCount) {
        super(ThESlot.EMPTY, index, xPosition, yPosition);
        this.itemHandler = handler;
        this.x = xPosition;
        this.y = yPosition;
        this.affectedBySlotCount = affectedBySlotCount;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.itemHandler.isItemValid(this.getSlotIndex(), stack);
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (this.itemHandler == null) {
            return;
        }
        ItemHandlerUtil.setStackInSlot(this.itemHandler, this.getSlotIndex(), stack);
        this.func_75218_e();
    }
    
    public ItemStack func_75211_c() {
        if (this.itemHandler == null) {
            return ItemStack.field_190927_a;
        }
        return this.itemHandler.getStackInSlot(this.getSlotIndex());
    }
    
    public ItemStack func_75209_a(final int amount) {
        if (this.itemHandler == null) {
            return ItemStack.field_190927_a;
        }
        return this.itemHandler.extractItem(this.getSlotIndex(), amount, false);
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return this.itemHandler != null && !this.itemHandler.extractItem(this.getSlotIndex(), 1, true).func_190926_b();
    }
    
    public int func_75219_a() {
        if (this.itemHandler == null) {
            return 0;
        }
        return this.itemHandler.getSlotLimit(this.getSlotIndex());
    }
    
    @SideOnly(Side.CLIENT)
    public int getBackgroundIconIndex() {
        return -1;
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBackgroundIcon() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasBackgroundIcon() {
        return this.getBackgroundIcon() != null && this.getBackgroundIconIndex() > -1;
    }
    
    public void recalculateY(final int slots) {
        this.field_75221_f = this.y;
        if (!this.affectedBySlotCount) {
            return;
        }
        this.field_75221_f += slots * 18;
    }
    
    static {
        ThESlot.EMPTY = (IInventory)new InventoryBasic("[Null]", true, 0);
    }
}
