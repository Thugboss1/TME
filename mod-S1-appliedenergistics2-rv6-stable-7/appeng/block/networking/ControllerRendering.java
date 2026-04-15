// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class ControllerRendering extends BlockRenderingCustomizer
{
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.modelCustomizer((loc, model) -> model);
    }
}
