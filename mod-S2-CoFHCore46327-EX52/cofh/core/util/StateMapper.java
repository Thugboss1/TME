// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class StateMapper extends StateMapperBase implements ItemMeshDefinition
{
    public final ModelResourceLocation location;
    
    public StateMapper(final String modName, final String fileName, final String modelName) {
        this.location = new ModelResourceLocation(modName + ":" + fileName, modelName);
    }
    
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        return this.location;
    }
    
    public ModelResourceLocation func_178113_a(final ItemStack stack) {
        return this.location;
    }
}
