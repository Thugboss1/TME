// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.misc;

import appeng.api.util.AEColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.IItemRendering;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ItemPaintBallRendering extends ItemRenderingCustomizer
{
    private static final ModelResourceLocation MODEL_NORMAL;
    private static final ModelResourceLocation MODEL_SHIMMER;
    
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.color(ItemPaintBallRendering::getColorFromItemstack);
        rendering.variants((ResourceLocation)ItemPaintBallRendering.MODEL_NORMAL, (ResourceLocation)ItemPaintBallRendering.MODEL_SHIMMER);
        rendering.meshDefinition(is -> ItemPaintBall.isLumen(is) ? ItemPaintBallRendering.MODEL_SHIMMER : ItemPaintBallRendering.MODEL_NORMAL);
    }
    
    private static int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final AEColor col = ((ItemPaintBall)stack.func_77973_b()).getColor(stack);
        final int colorValue = (stack.func_77952_i() >= 20) ? col.mediumVariant : col.mediumVariant;
        final int r = colorValue >> 16 & 0xFF;
        final int g = colorValue >> 8 & 0xFF;
        final int b = colorValue & 0xFF;
        if (stack.func_77952_i() >= 20) {
            final float fail = 0.7f;
            final int full = 76;
            return (int)(76.0f + r * 0.7f) << 16 | (int)(76.0f + g * 0.7f) << 8 | (int)(76.0f + b * 0.7f) | 0xFF000000;
        }
        return r << 16 | g << 8 | b | 0xFF000000;
    }
    
    static {
        MODEL_NORMAL = new ModelResourceLocation("appliedenergistics2:paint_ball");
        MODEL_SHIMMER = new ModelResourceLocation("appliedenergistics2:paint_ball_shimmer");
    }
}
