// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public interface IModelRegistry
{
    void registerItemVariants(final Item p0, final ResourceLocation... p1);
    
    void setCustomModelResourceLocation(final Item p0, final int p1, final ModelResourceLocation p2);
    
    void setCustomMeshDefinition(final Item p0, final ItemMeshDefinition p1);
    
    void setCustomStateMapper(final Block p0, final IStateMapper p1);
}
