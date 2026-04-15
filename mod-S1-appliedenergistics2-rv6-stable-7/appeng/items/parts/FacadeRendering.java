// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import net.minecraftforge.client.model.IModel;
import appeng.client.render.FacadeItemModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.ItemRenderingCustomizer;

public class FacadeRendering extends ItemRenderingCustomizer
{
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/facade", (IModel)new FacadeItemModel());
    }
}
