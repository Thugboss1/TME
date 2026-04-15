// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.ClickType;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public abstract class ContainerItem extends Container
{
    protected final InventoryPlayer inventoryPlayer;
    protected final World world;
    protected int blockedSlot;
    protected final EntityEquipmentSlot equipmentSlot;
    protected final ItemStack heldItem;
    protected final EntityPlayer player;
    public int internalSlots;
    
    public ContainerItem(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot entityEquipmentSlot, final ItemStack heldItem) {
        this.inventoryPlayer = inventoryPlayer;
        this.world = world;
        this.player = inventoryPlayer.field_70458_d;
        this.equipmentSlot = entityEquipmentSlot;
        this.heldItem = heldItem.func_77946_l();
        this.updateSlots();
    }
    
    protected void updateSlots() {
        this.internalSlots = this.addSlots();
        this.blockedSlot = this.inventoryPlayer.field_70461_c + 27 + this.internalSlots;
    }
    
    abstract int addSlots();
    
    public EntityEquipmentSlot getEquipmentSlot() {
        return this.equipmentSlot;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int slot) {
        ItemStack oldStackInSlot = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            oldStackInSlot = stackInSlot.func_77946_l();
            if (slot < this.internalSlots) {
                if (!this.func_75135_a(stackInSlot, this.internalSlots, this.internalSlots + 36, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (this.allowShiftclicking() && !stackInSlot.func_190926_b()) {
                boolean b = true;
                for (int i = 0; i < this.internalSlots; ++i) {
                    final Slot s = this.field_75151_b.get(i);
                    if (s != null && s.func_75214_a(stackInSlot)) {
                        if (!s.func_75211_c().func_190926_b()) {
                            if (!ItemStack.func_179545_c(stackInSlot, s.func_75211_c())) {
                                continue;
                            }
                            if (!Utils.compareItemNBT(stackInSlot, s.func_75211_c())) {
                                continue;
                            }
                        }
                        int space = Math.min(s.func_178170_b(stackInSlot), stackInSlot.func_77976_d());
                        if (!s.func_75211_c().func_190926_b()) {
                            space -= s.func_75211_c().func_190916_E();
                        }
                        if (space > 0) {
                            ItemStack insert = stackInSlot;
                            if (space < stackInSlot.func_190916_E()) {
                                insert = stackInSlot.func_77979_a(space);
                            }
                            if (this.func_75135_a(insert, i, i + 1, true)) {
                                b = false;
                            }
                        }
                    }
                }
                if (b) {
                    return ItemStack.field_190927_a;
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            slotObject.field_75224_c.func_70296_d();
            if (stackInSlot.func_190916_E() == oldStackInSlot.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(this.player, oldStackInSlot);
            this.updatePlayerItem();
            this.func_75142_b();
        }
        return oldStackInSlot;
    }
    
    protected boolean allowShiftclicking() {
        return true;
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return ItemStack.func_179545_c(this.player.func_184582_a(this.equipmentSlot), this.heldItem);
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int par1, final int par2, final ClickType par3, final EntityPlayer par4EntityPlayer) {
        if (par1 == this.blockedSlot || (par3 == ClickType.SWAP && par2 == par4EntityPlayer.field_71071_by.field_70461_c)) {
            return ItemStack.field_190927_a;
        }
        final ItemStack ret = super.func_184996_a(par1, par2, par3, par4EntityPlayer);
        this.updatePlayerItem();
        return ret;
    }
    
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        if (!this.world.field_72995_K) {
            this.updatePlayerItem();
        }
    }
    
    protected void updatePlayerItem() {
    }
}
