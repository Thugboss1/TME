// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface ISpeciesDisplayHelper<I extends IIndividual, S extends IAlleleSpecies>
{
    ItemStack getDisplayStack(final IAlleleSpecies p0, final ISpeciesType p1);
    
    ItemStack getDisplayStack(final IAlleleSpecies p0);
}
