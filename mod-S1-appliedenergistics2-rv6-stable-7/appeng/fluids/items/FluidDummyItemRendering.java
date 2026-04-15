// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.items;

import net.minecraftforge.client.model.IModel;
import appeng.client.render.DummyFluidItemModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.ItemRenderingCustomizer;

public class FluidDummyItemRendering extends ItemRenderingCustomizer
{
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/dummy_fluid_item", (IModel)new DummyFluidItemModel());
    }
}
