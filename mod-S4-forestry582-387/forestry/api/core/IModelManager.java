// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Deprecated
@SideOnly(Side.CLIENT)
public interface IModelManager
{
    void registerItemModel(final Item p0, final int p1, final String p2, final String p3);
    
    void registerItemModel(final Item p0, final int p1, final String p2);
    
    void registerItemModel(final Item p0, final int p1);
    
    ModelResourceLocation getModelLocation(final Item p0);
    
    ModelResourceLocation getModelLocation(final String p0);
    
    ModelResourceLocation getModelLocation(final String p0, final String p1);
    
    void registerItemModel(final Item p0, final ItemMeshDefinition p1);
}
