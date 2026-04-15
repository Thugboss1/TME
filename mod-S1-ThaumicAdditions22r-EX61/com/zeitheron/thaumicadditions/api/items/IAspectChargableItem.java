// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.items;

import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;

public interface IAspectChargableItem
{
    AspectList getHeldAspects(final ItemStack p0);
    
    boolean canAcceptAspect(final ItemStack p0, final Aspect p1);
    
    int getMaxAspectCount(final ItemStack p0, final Aspect p1);
    
    int acceptAspect(final ItemStack p0, final Aspect p1, final int p2);
    
    int extractAspect(final ItemStack p0, final Aspect p1, final int p2);
    
    Aspect getCurrentRequest(final ItemStack p0);
    
    public static class AspectChargableItemHelper
    {
        public static AspectList getAspects(final ItemStack stack) {
            final AspectList al = new AspectList();
            if (stack.func_77942_o()) {
                al.readFromNBT(stack.func_77978_p());
            }
            return al;
        }
        
        public static void setAspects(final ItemStack stack, final AspectList list) {
            if (!stack.func_77942_o()) {
                stack.func_77982_d(new NBTTagCompound());
            }
            list.writeToNBT(stack.func_77978_p());
        }
    }
}
