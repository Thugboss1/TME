// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.cablebus.CableBusModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.core.features.registries.PartModels;
import appeng.bootstrap.BlockRenderingCustomizer;

public class CableBusRendering extends BlockRenderingCustomizer
{
    private final PartModels partModels;
    
    public CableBusRendering(final PartModels partModels) {
        this.partModels = partModels;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.builtInModel("models/block/builtin/cable_bus", (IModel)new CableBusModel(this.partModels));
        rendering.blockColor((IBlockColor)new CableBusColor());
        rendering.modelCustomizer((loc, model) -> model);
    }
}
