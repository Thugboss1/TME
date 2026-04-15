// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IFruitFamily;
import java.util.Collection;
import net.minecraftforge.common.EnumPlantType;
import forestry.api.genetics.IAlleleProperty;
import forestry.api.genetics.IAlleleSpecies;

public interface IAlleleTreeSpecies extends IAlleleSpecies, IAlleleProperty<IAlleleTreeSpecies>
{
    ITreeRoot getRoot();
    
    EnumPlantType getPlantType();
    
    Collection<IFruitFamily> getSuitableFruit();
    
    ITreeGenerator getGenerator();
    
    float getRarity();
    
    IWoodProvider getWoodProvider();
    
    ILeafProvider getLeafProvider();
    
    IGrowthProvider getGrowthProvider();
    
    @SideOnly(Side.CLIENT)
    ILeafSpriteProvider getLeafSpriteProvider();
    
    @SideOnly(Side.CLIENT)
    int getGermlingColour(final EnumGermlingType p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getGermlingModel(final EnumGermlingType p0);
    
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1, final EnumGermlingType p2);
}
