// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.DriveModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;

public class DriveRendering extends BlockRenderingCustomizer
{
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.builtInModel("models/block/builtin/drive", (IModel)new DriveModel());
    }
}
