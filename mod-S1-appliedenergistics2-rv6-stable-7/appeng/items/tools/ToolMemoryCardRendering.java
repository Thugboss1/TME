// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.MemoryCardModel;
import appeng.bootstrap.IItemRendering;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ToolMemoryCardRendering extends ItemRenderingCustomizer
{
    private static final ResourceLocation MODEL;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/builtin/memory_card", (IModel)new MemoryCardModel());
        rendering.model(new ModelResourceLocation(ToolMemoryCardRendering.MODEL, "inventory")).variants(ToolMemoryCardRendering.MODEL);
    }
    
    static {
        MODEL = new ResourceLocation("appliedenergistics2", "builtin/memory_card");
    }
}
