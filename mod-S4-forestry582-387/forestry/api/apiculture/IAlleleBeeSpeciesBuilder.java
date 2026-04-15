// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAlleleSpeciesBuilder;

public interface IAlleleBeeSpeciesBuilder extends IAlleleSpeciesBuilder
{
    IAlleleBeeSpecies build();
    
    IAlleleBeeSpeciesBuilder addProduct(final ItemStack p0, final Float p1);
    
    IAlleleBeeSpeciesBuilder addSpecialty(final ItemStack p0, final Float p1);
    
    IAlleleBeeSpeciesBuilder setJubilanceProvider(final IJubilanceProvider p0);
    
    IAlleleBeeSpeciesBuilder setNocturnal();
    
    IAlleleBeeSpeciesBuilder setCustomBeeModelProvider(final IBeeModelProvider p0);
    
    IAlleleBeeSpeciesBuilder setCustomBeeSpriteColourProvider(final IBeeSpriteColourProvider p0);
}
