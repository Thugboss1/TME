// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.ISpeciesRoot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Set;
import forestry.api.genetics.IAlleleSpecies;

public interface IAlleleButterflySpecies extends IAlleleSpecies
{
    IButterflyRoot getRoot();
    
    String getEntityTexture();
    
    String getItemTexture();
    
    Set<BiomeDictionary.Type> getSpawnBiomes();
    
    boolean strictSpawnMatch();
    
    float getRarity();
    
    float getFlightDistance();
    
    boolean isNocturnal();
    
    Map<ItemStack, Float> getButterflyLoot();
    
    Map<ItemStack, Float> getCaterpillarLoot();
    
    @SideOnly(Side.CLIENT)
    void registerSprites();
}
