// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IGenome;

public interface ITreeGenome extends IGenome
{
    IAlleleTreeSpecies getPrimary();
    
    IAlleleTreeSpecies getSecondary();
    
    IFruitProvider getFruitProvider();
    
    float getHeight();
    
    float getFertility();
    
    float getYield();
    
    float getSappiness();
    
    int getMaturationTime();
    
    int getGirth();
    
    boolean getFireproof();
    
    IAlleleLeafEffect getEffect();
    
    ItemStack getDecorativeLeaves();
    
    boolean matchesTemplateGenome();
}
