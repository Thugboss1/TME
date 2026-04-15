// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;

public interface IRecipeInfo
{
    void readFromNBT(final NBTTagCompound p0);
    
    NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    IRecipeType getRecipeType();
    
    boolean isValid();
    
    List<IPackagePattern> getPatterns();
    
    List<ItemStack> getInputs();
    
    List<ItemStack> getOutputs();
    
    void generateFromStacks(final List<ItemStack> p0, final List<ItemStack> p1, final World p2);
    
    Int2ObjectMap<ItemStack> getEncoderStacks();
    
    default boolean validPatternIndex(final int index) {
        return index >= 0 && index < this.getPatterns().size();
    }
    
    boolean equals(final Object p0);
    
    int hashCode();
}
