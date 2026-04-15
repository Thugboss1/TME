// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.proxy.BlockRegistry;

public class PitifulFuelGeneratorTile extends AbstractFuelGenerator
{
    public PitifulFuelGeneratorTile() {
        super(PitifulFuelGeneratorTile.class.getName().hashCode());
    }
    
    public static long getEnergy(final int burnTime) {
        return burnTime / BlockRegistry.pitifulFuelGeneratorBlock.getTimeModifier();
    }
    
    public static boolean acceptsInputStack(final ItemStack stack) {
        return !stack.func_190926_b() && TileEntityFurnace.func_145954_b(stack) && isWoodRelated(stack);
    }
    
    public static boolean isWoodRelated(final ItemStack stack) {
        final String[] array;
        final String[] woods = array = new String[] { "logWood", "plankWood", "slabWood", "stairWood", "fenceWood", "fenceGateWood", "doorWood", "stickWood" };
        for (final String wood : array) {
            if (ItemStackUtils.isStackOreDict(stack, wood)) {
                return true;
            }
        }
        return false;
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
        return BlockRegistry.pitifulFuelGeneratorBlock.getBurnTimeMultiplier();
    }
}
