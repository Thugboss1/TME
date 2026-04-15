// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import jeresources.api.drop.PlantDrop;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.ItemStack;

public interface IPlantRegistry
{
    void register(final ItemStack p0, final IPlantable p1, final PlantDrop... p2);
    
    void register(final ItemStack p0, final PlantDrop... p1);
    
     <T extends Item & IPlantable> void register(final T p0, final PlantDrop... p1);
    
    void registerWithSoil(final ItemStack p0, final IPlantable p1, final IBlockState p2, final PlantDrop... p3);
    
    void registerWithSoil(final ItemStack p0, final IBlockState p1, final PlantDrop... p2);
    
     <T extends Item & IPlantable> void registerWithSoil(final T p0, final IBlockState p1, final PlantDrop... p2);
    
    void registerDrops(@Nonnull final ItemStack p0, final PlantDrop... p1);
}
