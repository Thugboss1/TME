// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import java.util.ArrayList;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import net.minecraft.item.Item;

public class ItemSaltEssence extends Item implements IEssentiaContainerItem
{
    public ItemSaltEssence() {
        this.func_77655_b("salt_essence");
        this.func_77625_d(64);
        this.func_77627_a(true);
    }
    
    public int getItemColor(final ItemStack stack, final int layer) {
        if (layer == 0) {
            final AspectList al = this.getAspects(stack);
            return AspectUtil.getColor(al, true);
        }
        return 16777215;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        final List<String> taken = new ArrayList<String>();
        if (this.func_194125_a(tab)) {
            for (final Aspect tag : Aspect.aspects.values()) {
                if (taken.contains(tag.getTag())) {
                    continue;
                }
                taken.add(tag.getTag());
                final ItemStack i = new ItemStack((Item)this);
                this.setAspects(i, new AspectList().add(tag, 1));
                items.add((Object)i);
            }
        }
    }
    
    public AspectList getAspects(final ItemStack itemstack) {
        if (itemstack.func_77942_o()) {
            final AspectList aspects = new AspectList();
            aspects.readFromNBT(itemstack.func_77978_p());
            return (aspects.size() > 0) ? aspects : null;
        }
        return null;
    }
    
    public void setAspects(final ItemStack itemstack, final AspectList aspects) {
        if (!itemstack.func_77942_o()) {
            itemstack.func_77982_d(new NBTTagCompound());
        }
        aspects.writeToNBT(itemstack.func_77978_p());
        itemstack.func_77978_p().func_82580_o("Color");
    }
    
    public boolean ignoreContainedAspects() {
        return false;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int par4, final boolean par5) {
        if (!world.field_72995_K && !stack.func_77942_o()) {
            final Aspect[] displayAspects = (Aspect[])Aspect.aspects.values().toArray(new Aspect[0]);
            this.setAspects(stack, new AspectList().add(displayAspects[world.field_73012_v.nextInt(displayAspects.length)], 1));
        }
        super.func_77663_a(stack, world, entity, par4, par5);
    }
    
    public void func_77622_d(final ItemStack stack, final World world, final EntityPlayer player) {
        if (!world.field_72995_K && !stack.func_77942_o()) {
            final Aspect[] displayAspects = (Aspect[])Aspect.aspects.values().toArray(new Aspect[0]);
            this.setAspects(stack, new AspectList().add(displayAspects[world.field_73012_v.nextInt(displayAspects.length)], 1));
        }
    }
}
