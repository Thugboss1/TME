// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.IModel;
import appeng.bootstrap.IItemRendering;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ItemEncodedPatternRendering extends ItemRenderingCustomizer
{
    private static final ResourceLocation MODEL;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/builtin/encoded_pattern", (IModel)new ItemEncodedPatternModel());
        rendering.model(new ModelResourceLocation(ItemEncodedPatternRendering.MODEL, "inventory")).variants(ItemEncodedPatternRendering.MODEL);
    }
    
    static {
        MODEL = new ResourceLocation("appliedenergistics2", "builtin/encoded_pattern");
    }
}
