// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.models;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class DefaultStateMapper extends StateMapperBase
{
    private final ResourceLocation resourceLocation;
    
    public DefaultStateMapper(final ResourceLocation resourceLocation) {
        this.resourceLocation = resourceLocation;
    }
    
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        return new ModelResourceLocation(this.resourceLocation, "normal");
    }
}
