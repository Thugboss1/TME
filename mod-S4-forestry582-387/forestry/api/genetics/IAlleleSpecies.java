// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.util.NonNullList;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IAlleleSpecies extends IAllele
{
    ISpeciesRoot getRoot();
    
    String getDescription();
    
    String getBinomial();
    
    String getAuthority();
    
    IClassification getBranch();
    
    int getComplexity();
    
    float getResearchSuitability(final ItemStack p0);
    
    NonNullList<ItemStack> getResearchBounty(final World p0, final GameProfile p1, final IIndividual p2, final int p3);
    
    EnumTemperature getTemperature();
    
    EnumHumidity getHumidity();
    
    boolean hasEffect();
    
    boolean isSecret();
    
    boolean isCounted();
    
    int getSpriteColour(final int p0);
}
