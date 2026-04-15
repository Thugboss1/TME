// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import forestry.api.genetics.IAlleleProperty;
import forestry.api.genetics.IAlleleSpecies;

public interface IAlleleFlowerSpecies extends IAlleleSpecies, IAlleleProperty<IAlleleFlowerSpecies>
{
    IFlowerType getType();
    
    EnumAcidity getPH();
    
    EnumMoisture getMoisture();
    
    @SideOnly(Side.CLIENT)
    int getFlowerColor(final EnumFlowerStage p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getFlowerModel(final EnumFlowerStage p0, final boolean p1);
    
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1, final EnumFlowerStage p2);
}
