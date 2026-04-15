// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.tools;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.Item;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class PortableWiredDischarger extends PortableWiredCharger
{
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwd, 1, 0));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwd, 1, 1));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwd, 1, 2));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwd, 1, 3));
        }
    }
    
    @Override
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        int energy = ItemNBTHelper.getInteger(stack, "Energy", 0);
        final int energyReceived = Math.min(this.getCapacity(stack) - energy, maxReceive);
        if (!simulate) {
            energy += energyReceived;
            ItemNBTHelper.setInteger(stack, "Energy", energy);
        }
        return energyReceived;
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer) || world.field_72995_K) {
            return;
        }
        this.updateActive(stack);
        final EntityPlayer player = (EntityPlayer)entity;
        if (this.active) {
            if (player.func_184614_ca() != stack && player.func_184592_cb() != stack) {
                this.unplug(stack, player);
            }
            else if (this.getTileEntity(stack, world) != null) {
                this.checkDistance(stack, world, player);
                if (this.getEnergyStored(stack) > 0) {
                    this.sendEnergyToSource(stack, world);
                }
            }
            else {
                this.unplug(stack, player);
            }
        }
    }
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        final boolean isPWC = oldStack.func_77973_b() instanceof PortableWiredDischarger && newStack.func_77973_b() instanceof PortableWiredDischarger;
        final boolean isSameDamage = oldStack.func_77973_b().getDamage(oldStack) % 4 == newStack.func_77973_b().getDamage(newStack) % 4;
        return !isPWC || !isSameDamage;
    }
}
