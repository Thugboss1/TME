// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.containers.slots;

import com.verdantartifice.thaumicwonders.common.items.catalysts.ICatalystStone;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileCatalyzationChamber;
import net.minecraft.inventory.Slot;

public class SlotCatalyzationStone extends Slot
{
    private TileCatalyzationChamber tileEntity;
    
    public SlotCatalyzationStone(final TileCatalyzationChamber tileEntity, final int index, final int xPosition, final int yPosition) {
        super((IInventory)null, index, xPosition, yPosition);
        this.tileEntity = tileEntity;
    }
    
    public ItemStack func_75211_c() {
        return this.tileEntity.getEquippedStone();
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (this.tileEntity.setEquippedStone(stack)) {
            if (stack != null && !stack.func_190926_b() && stack.func_190916_E() > this.func_75219_a()) {
                stack.func_190920_e(this.func_75219_a());
            }
            this.func_75218_e();
        }
    }
    
    public void func_75218_e() {
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public ItemStack func_75209_a(final int amount) {
        if (this.func_75211_c().func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.func_75211_c().func_190916_E() <= amount) {
            final ItemStack stack = this.func_75211_c();
            this.func_75215_d(ItemStack.field_190927_a);
            return stack;
        }
        final ItemStack stack = this.func_75211_c().func_77979_a(amount);
        if (this.func_75211_c().func_190916_E() == 0) {
            this.func_75215_d(ItemStack.field_190927_a);
        }
        return stack;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack == null || stack.func_190926_b() || stack.func_77973_b() instanceof ICatalystStone;
    }
}
