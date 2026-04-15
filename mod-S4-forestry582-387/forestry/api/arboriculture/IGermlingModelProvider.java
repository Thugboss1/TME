// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;

public interface IGermlingModelProvider
{
    @SideOnly(Side.CLIENT)
    void registerModels(final Item p0, final IModelManager p1, final EnumGermlingType p2);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getModel(final EnumGermlingType p0);
    
    int getSpriteColor(final EnumGermlingType p0, final int p1);
}
