// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;

public interface IFlowerType<I extends IFlowerType<I>> extends Comparable<I>
{
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1, final EnumFlowerStage p2);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getModel(final EnumFlowerStage p0, final boolean p1);
    
    String getName();
    
    int getSections();
    
    int ordinal();
}
