// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.genetics.IAlleleSpecies;

public interface IAlleleBeeSpecies extends IAlleleSpecies
{
    IBeeRoot getRoot();
    
    boolean isNocturnal();
    
    Map<ItemStack, Float> getProductChances();
    
    Map<ItemStack, Float> getSpecialtyChances();
    
    boolean isJubilant(final IBeeGenome p0, final IBeeHousing p1);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getModel(final EnumBeeType p0);
    
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1);
}
