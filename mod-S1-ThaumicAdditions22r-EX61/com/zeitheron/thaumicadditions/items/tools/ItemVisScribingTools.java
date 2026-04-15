// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.tools;

import net.minecraft.entity.EntityLivingBase;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thaumcraft.api.items.IRechargable;
import thaumcraft.api.items.IScribeTools;
import net.minecraft.item.Item;

public class ItemVisScribingTools extends Item implements IScribeTools, IRechargable
{
    public static final int RATIO = 3;
    
    public ItemVisScribingTools() {
        this.func_77655_b("vis_scribing_tools");
        this.func_77625_d(1);
        this.func_77656_e(150);
        this.func_77627_a(false);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            ItemStack stack = new ItemStack((Item)this);
            stack.func_77964_b(stack.func_77958_k());
            items.add((Object)stack);
            stack = new ItemStack((Item)this);
            stack.func_77964_b(0);
            items.add((Object)stack);
        }
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("tc.charge", (stack.func_77958_k() - damage) / 3);
        super.setDamage(stack, damage);
    }
    
    public int getDamage(final ItemStack stack) {
        stack.func_77964_b(stack.func_77958_k() - RechargeHelper.getCharge(stack) * 3);
        return super.getDamage(stack);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 16711909;
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase ent) {
        stack.func_77964_b(stack.func_77958_k() - RechargeHelper.getCharge(stack) * 3);
        return this.getMaxDamage(stack) / 3;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase ent) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
}
