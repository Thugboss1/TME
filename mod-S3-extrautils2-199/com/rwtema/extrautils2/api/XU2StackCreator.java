// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;

public abstract class XU2StackCreator
{
    @Nullable
    public static XU2StackCreator INSTANCE;
    
    public abstract ItemStack getGoldenLassoCraftingStack(final Class<? extends EntityLivingBase> p0);
    
    public abstract ItemStack getGoldenLassoCraftingStackVillagerRequiresContract();
    
    public abstract ItemStack getConfiguredCreativeChest(final ItemStack p0, final boolean p1, final boolean p2);
    
    public abstract ItemStack getConfiguredCreativeHarvestBlock(final ItemStack p0, final boolean p1);
    
    public abstract ItemStack getConfiguredCreativeDrum(final FluidStack p0);
    
    public abstract ItemStack getConfiguredCreativeEnergyBlock(final boolean p0);
}
