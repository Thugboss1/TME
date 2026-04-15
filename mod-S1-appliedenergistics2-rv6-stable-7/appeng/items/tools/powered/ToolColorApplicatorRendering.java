// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import appeng.api.util.AEColor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.ColorApplicatorModel;
import appeng.bootstrap.IItemRendering;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ToolColorApplicatorRendering extends ItemRenderingCustomizer
{
    private static final ModelResourceLocation MODEL_COLORED;
    private static final ModelResourceLocation MODEL_UNCOLORED;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/builtin/color_applicator_colored", (IModel)new ColorApplicatorModel());
        rendering.variants((ResourceLocation)ToolColorApplicatorRendering.MODEL_COLORED, (ResourceLocation)ToolColorApplicatorRendering.MODEL_UNCOLORED);
        rendering.color(this::getColor);
        rendering.meshDefinition(this::getMesh);
    }
    
    private ModelResourceLocation getMesh(final ItemStack itemStack) {
        final AEColor col = ((ToolColorApplicator)itemStack.func_77973_b()).getActiveColor(itemStack);
        return (col != null) ? ToolColorApplicatorRendering.MODEL_COLORED : ToolColorApplicatorRendering.MODEL_UNCOLORED;
    }
    
    private int getColor(final ItemStack itemStack, final int idx) {
        if (idx == 0) {
            return -1;
        }
        final AEColor col = ((ToolColorApplicator)itemStack.func_77973_b()).getActiveColor(itemStack);
        if (col == null) {
            return -1;
        }
        switch (idx) {
            case 1: {
                return col.blackVariant;
            }
            case 2: {
                return col.mediumVariant;
            }
            case 3: {
                return col.whiteVariant;
            }
            default: {
                return -1;
            }
        }
    }
    
    static {
        MODEL_COLORED = new ModelResourceLocation(new ResourceLocation("appliedenergistics2", "builtin/color_applicator_colored"), "inventory");
        MODEL_UNCOLORED = new ModelResourceLocation(new ResourceLocation("appliedenergistics2", "color_applicator_uncolored"), "inventory");
    }
}
