// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.init.Items;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.proxy.BlockRegistry;

public class PetrifiedFuelGeneratorTile extends AbstractFuelGenerator
{
    public PetrifiedFuelGeneratorTile() {
        super(PetrifiedFuelGeneratorTile.class.getName().hashCode());
    }
    
    public static long getEnergy(final int burnTime) {
        return burnTime / BlockRegistry.petrifiedFuelGeneratorBlock.getTimeModifier();
    }
    
    public static boolean acceptsInputStack(final ItemStack stack) {
        return !stack.func_190926_b() && TileEntityFurnace.func_145954_b(stack) && !stack.func_77973_b().equals(Items.field_151129_at) && !stack.func_77973_b().equals(ForgeModContainer.getInstance().universalBucket) && getEnergy(TileEntityFurnace.func_145952_a(stack)) > 0L && !stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    @Override
    public boolean acceptsItemStack(final ItemStack stack) {
        return acceptsInputStack(stack);
    }
    
    @Override
    public long getEnergyProduced(final int burnTime) {
        return getEnergy(burnTime);
    }
    
    @Override
    public float getMultiplier() {
        return BlockRegistry.petrifiedFuelGeneratorBlock.getBurnTimeMultiplier();
    }
}
