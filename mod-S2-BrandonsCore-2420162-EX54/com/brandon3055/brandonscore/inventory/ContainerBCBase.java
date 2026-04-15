// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.inventory;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class ContainerBCBase<T extends TileBCBase> extends Container
{
    public T tile;
    protected EntityPlayer player;
    
    public ContainerBCBase() {
    }
    
    public ContainerBCBase(final T tile) {
        this.tile = tile;
    }
    
    public ContainerBCBase(final EntityPlayer player, final T tile) {
        this(tile);
        this.player = player;
    }
    
    public ContainerBCBase addPlayerSlots(final int posX, final int posY) {
        return this.addPlayerSlots(posX, posY, 4);
    }
    
    public ContainerBCBase addPlayerSlots(final int posX, final int posY, final int hotbarSpacing) {
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a((Slot)new SlotCheckValid((IInventory)this.player.field_71071_by, x, posX + 18 * x, posY + 54 + hotbarSpacing));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                this.func_75146_a((Slot)new SlotCheckValid((IInventory)this.player.field_71071_by, x2 + y * 9 + 9, posX + 18 * x2, posY + y * 18));
            }
        }
        return this;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        this.tile.getDataManager().detectAndSendChangesToListeners(this.field_75149_d);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        if (listener instanceof EntityPlayerMP && this.tile != null) {
            this.tile.getDataManager().forcePlayerSync((EntityPlayerMP)listener);
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        if (this.tile instanceof IInventory) {
            return ((IInventory)this.tile).func_70300_a(playerIn);
        }
        return this.tile != null;
    }
    
    @Nullable
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public void func_75141_a(final int slotID, final ItemStack stack) {
        final Slot slot = this.func_75139_a(slotID);
        if (slot != null) {
            slot.func_75215_d(stack);
        }
    }
    
    public Slot func_75139_a(final int slotId) {
        if (slotId < this.field_75151_b.size() && slotId >= 0) {
            return this.field_75151_b.get(slotId);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190896_a(final List<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            final Slot slot = this.func_75139_a(i);
            if (slot != null) {
                slot.func_75215_d((ItemStack)stacks.get(i));
            }
        }
    }
}
