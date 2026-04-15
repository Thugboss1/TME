// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import com.zeitheron.hammercore.utils.color.Rainbow;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.internal.items.ICustomEnchantColorItem;
import net.minecraft.item.Item;

public class ItemDisenchantingFabric extends Item implements ICustomEnchantColorItem
{
    public ItemDisenchantingFabric() {
        this.func_77655_b("disenchant_fabric");
        this.func_77625_d(1);
        this.func_77656_e(32);
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return !repair.func_190926_b() && repair.func_77973_b() == ItemsTC.fabric;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return !this.getContainerItem(stack).func_190926_b();
    }
    
    public ItemStack getContainerItem(ItemStack itemStack) {
        itemStack = itemStack.func_77946_l();
        itemStack.func_77964_b(itemStack.func_77952_i() + 1);
        if (itemStack.func_77952_i() >= this.getMaxDamage(itemStack)) {
            return ItemStack.field_190927_a;
        }
        return itemStack;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public int getEnchantEffectColor(final ItemStack stack) {
        return Rainbow.doIt(0L, 5000L);
    }
}
