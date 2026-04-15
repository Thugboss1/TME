// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class QuantumBridgeRendering extends BlockRenderingCustomizer
{
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.builtInModel("models/block/qnb/qnb_formed", (IModel)new QnbFormedModel());
        rendering.modelCustomizer((location, model) -> model);
    }
}
