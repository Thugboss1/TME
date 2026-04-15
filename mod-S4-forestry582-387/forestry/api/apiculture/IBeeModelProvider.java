// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;

public interface IBeeModelProvider
{
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getModel(final EnumBeeType p0);
}
